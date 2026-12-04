package ma.estk.livraison.service.impl;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import ma.estk.livraison.dao.ColisDao;
import ma.estk.livraison.dao.LivreurDao;
import ma.estk.livraison.dao.TourneeDao;
import ma.estk.livraison.domain.IntrouvableException;
import ma.estk.livraison.domain.Tournee;
import ma.estk.livraison.domain.ValidationException;
import ma.estk.livraison.service.TourneeService;

public class TourneeServiceImpl implements TourneeService {

    private final DataSource ds;
    private final TourneeDao tournees;
    private final LivreurDao livreurs;
    private final ColisDao colis;

    public TourneeServiceImpl(DataSource ds, TourneeDao tournees, LivreurDao livreurs, ColisDao colis) {
        this.ds = ds;
        this.tournees = tournees;
        this.livreurs = livreurs;
        this.colis = colis;
    }

    @Override
    public List<Tournee> tous() {
        try (Connection cnx = ds.getConnection()) {
            return tournees.tous(cnx);
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public Tournee trouver(long id) {
        try (Connection cnx = ds.getConnection()) {
            return tournees.trouver(cnx, id)
                    .orElseThrow(() -> new IntrouvableException("Tournée " + id));
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public long enregistrer(Tournee tournee) {
        valider(tournee);
        try (Connection cnx = ds.getConnection()) {
            if (livreurs.trouver(cnx, tournee.getLivreurId()).isEmpty()) {
                throw new ValidationException(Map.of("livreurId", "Livreur introuvable"));
            }
            if (tournee.getId() == null) {
                return tournees.ajouter(cnx, tournee);
            }
            Tournee existante = tournees.trouver(cnx, tournee.getId())
                    .orElseThrow(() -> new IntrouvableException("Tournée " + tournee.getId()));
            if (existante.getVille() != tournee.getVille() && existante.getNombreColis() > 0) {
                throw new ValidationException(Map.of("ville",
                        "Impossible de changer la ville d'une tournée qui contient des colis"));
            }
            if (!tournees.modifier(cnx, tournee)) {
                throw new IntrouvableException("Tournée " + tournee.getId());
            }
            return tournee.getId();
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public void supprimer(long id) {
        try (Connection cnx = ds.getConnection()) {
            cnx.setAutoCommit(false);
            try {
                if (colis.compterLivresParTournee(cnx, id) > 0) {
                    throw new ValidationException(Map.of("_global",
                            "Impossible de supprimer une tournée qui contient des colis livrés"));
                }
                colis.detacherDeLaTournee(cnx, id);
                if (!tournees.supprimer(cnx, id)) {
                    throw new IntrouvableException("Tournée " + id);
                }
                cnx.commit();
            } catch (SQLException | RuntimeException ex) {
                cnx.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public void affecter(long tourneeId, long colisId) {
        try (Connection cnx = ds.getConnection()) {
            cnx.setAutoCommit(false);
            try {
                if (tournees.trouver(cnx, tourneeId).isEmpty()) {
                    throw new IntrouvableException("Tournée " + tourneeId);
                }
                if (colis.compterParTournee(cnx, tourneeId) >= Tournee.CAPACITE_MAX) {
                    throw new ValidationException(Map.of("_global",
                            "La tournée est complète (10 colis maximum)"));
                }
                if (!colis.affecter(cnx, colisId, tourneeId)) {
                    throw new ValidationException(Map.of("_global",
                            "Ce colis n'est plus disponible pour cette tournée"));
                }
                cnx.commit();
            } catch (SQLException | RuntimeException ex) {
                cnx.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public long compterAujourdhui() {
        try (Connection cnx = ds.getConnection()) {
            return tournees.compterAujourdhui(cnx);
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    private void valider(Tournee tournee) {
        Map<String, String> erreurs = new LinkedHashMap<>();
        if (tournee.getDate() == null) {
            erreurs.put("date", "Obligatoire");
        }
        if (tournee.getVille() == null) {
            erreurs.put("ville", "Obligatoire");
        }
        if (!erreurs.isEmpty()) {
            throw new ValidationException(erreurs);
        }
    }
}ss