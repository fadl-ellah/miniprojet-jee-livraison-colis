package ma.estk.livraison.service.impl;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import ma.estk.livraison.dao.LivreurDao;
import ma.estk.livraison.dao.TourneeDao;
import ma.estk.livraison.domain.IntrouvableException;
import ma.estk.livraison.domain.Livreur;
import ma.estk.livraison.domain.ValidationException;
import ma.estk.livraison.service.LivreurService;

public class LivreurServiceImpl implements LivreurService {

    private final DataSource ds;
    private final LivreurDao livreurs;
    private final TourneeDao tournees;

    public LivreurServiceImpl(DataSource ds, LivreurDao livreurs, TourneeDao tournees) {
        this.ds = ds;
        this.livreurs = livreurs;
        this.tournees = tournees;
    }

    @Override
    public List<Livreur> tous() {
        try (Connection cnx = ds.getConnection()) {
            return livreurs.tous(cnx);
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public Livreur trouver(long id) {
        try (Connection cnx = ds.getConnection()) {
            return livreurs.trouver(cnx, id)
                    .orElseThrow(() -> new IntrouvableException("Livreur " + id));
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public long enregistrer(Livreur livreur) {
        valider(livreur);
        try (Connection cnx = ds.getConnection()) {
            if (livreur.getId() == null) {
                return livreurs.ajouter(cnx, livreur);
            }
            if (!livreurs.modifier(cnx, livreur)) {
                throw new IntrouvableException("Livreur " + livreur.getId());
            }
            return livreur.getId();
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public void supprimer(long id) {
        try (Connection cnx = ds.getConnection()) {
            if (tournees.compterParLivreur(cnx, id) > 0) {
                throw new ValidationException(
                        Map.of("_global", "Impossible de supprimer un livreur qui a des tournées"));
            }
            if (!livreurs.supprimer(cnx, id)) {
                throw new IntrouvableException("Livreur " + id);
            }
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    private void valider(Livreur livreur) {
        Map<String, String> erreurs = new LinkedHashMap<>();
        if (livreur.getNom() == null || livreur.getNom().isBlank() || livreur.getNom().length() > 100) {
            erreurs.put("nom", "Le nom est obligatoire");
        }
        if (livreur.getTelephone() == null || !livreur.getTelephone().matches("0\\d{9}")) {
            erreurs.put("telephone", "Le téléphone doit comporter 10 chiffres et commencer par 0");
        }
        if (!erreurs.isEmpty()) {
            throw new ValidationException(erreurs);
        }
    }
}