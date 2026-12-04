package ma.estk.livraison.service.impl;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import ma.estk.livraison.dao.ColisDao;
import ma.estk.livraison.domain.Colis;
import ma.estk.livraison.domain.IntrouvableException;
import ma.estk.livraison.domain.ValidationException;
import ma.estk.livraison.domain.Ville;
import ma.estk.livraison.service.ColisService;

public class ColisServiceImpl implements ColisService {

    private final DataSource ds;
    private final ColisDao colis;

    public ColisServiceImpl(DataSource ds, ColisDao colis) {
        this.ds = ds;
        this.colis = colis;
    }

    @Override
    public List<Colis> rechercher(String texte, Boolean livre) {
        try (Connection cnx = ds.getConnection()) {
            return colis.rechercher(cnx, texte, livre);
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public Colis trouver(long id) {
        try (Connection cnx = ds.getConnection()) {
            return colis.trouver(cnx, id)
                    .orElseThrow(() -> new IntrouvableException("Colis " + id));
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public long enregistrer(Colis c) {
        valider(c);
        try (Connection cnx = ds.getConnection()) {
            cnx.setAutoCommit(false);
            try {
                if (colis.numeroExiste(cnx, c.getNumeroSuivi(), c.getId())) {
                    throw TraductionSql.erreur("numeroSuivi", "Ce numéro de suivi existe déjà");
                }
                long id;
                if (c.getId() == null) {
                    id = colis.ajouter(cnx, c);
                } else {
                    Colis existant = colis.trouver(cnx, c.getId())
                            .orElseThrow(() -> new IntrouvableException("Colis " + c.getId()));
                    verifierModifiable(existant, c);
                    if (!colis.modifier(cnx, c)) {
                        throw TraductionSql.globale("Un colis livré ne peut plus être modifié");
                    }
                    id = c.getId();
                }
                cnx.commit();
                return id;
            } catch (SQLException | RuntimeException ex) {
                cnx.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public void supprimer(long id) {
        try (Connection cnx = ds.getConnection()) {
            Colis existant = colis.trouver(cnx, id)
                    .orElseThrow(() -> new IntrouvableException("Colis " + id));
            if (existant.isLivre()) {
                throw TraductionSql.globale("Un colis livré ne peut pas être supprimé");
            }
            colis.supprimer(cnx, id);
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public void marquerLivre(long id) {
        try (Connection cnx = ds.getConnection()) {
            Colis existant = colis.trouver(cnx, id)
                    .orElseThrow(() -> new IntrouvableException("Colis " + id));
            if (existant.isLivre()) {
                throw TraductionSql.globale("Ce colis est déjà livré");
            }
            if (existant.getTourneeId() == null) {
                throw TraductionSql.globale("Ce colis n'est affecté à aucune tournée");
            }
            if (!colis.marquerLivre(cnx, id)) {
                throw TraductionSql.globale("Ce colis ne peut pas être marqué comme livré");
            }
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public List<Colis> colisDeLaTournee(long tourneeId) {
        try (Connection cnx = ds.getConnection()) {
            return colis.parTournee(cnx, tourneeId);
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public List<Colis> colisDisponibles(Ville ville) {
        try (Connection cnx = ds.getConnection()) {
            return colis.disponibles(cnx, ville);
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public Map<String, Long> statistiques() {
        try (Connection cnx = ds.getConnection()) {
            return colis.statistiques(cnx);
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    @Override
    public List<Colis> derniers(int limite) {
        try (Connection cnx = ds.getConnection()) {
            return colis.recents(cnx, limite);
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }

    /** Règle 2 : un colis livré ne change plus ; et un colis affecté à une tournée garde sa ville. */
    private static void verifierModifiable(Colis existant, Colis nouveau) {
        if (existant.isLivre()) {
            throw TraductionSql.globale("Un colis livré ne peut plus être modifié");
        }
        if (existant.getTourneeId() != null && existant.getVille() != nouveau.getVille()) {
            throw TraductionSql.globale("Impossible de changer la ville d'un colis déjà affecté à une tournée");
        }
    }

    /** Validation des champs : toutes les erreurs sont rassemblées, champ par champ. */
    private static void valider(Colis c) {
        Map<String, String> erreurs = new LinkedHashMap<>();
        texte(erreurs, "numeroSuivi", c.getNumeroSuivi(), 30);
        if (!erreurs.containsKey("numeroSuivi") && !c.getNumeroSuivi().matches("P-\\d{3,}")) {
            erreurs.put("numeroSuivi", "Format attendu : P-001");
        }
        texte(erreurs, "expediteur", c.getExpediteur(), 100);
        texte(erreurs, "destinataire", c.getDestinataire(), 100);
        texte(erreurs, "adresse", c.getAdresse(), 200);
        if (c.getVille() == null) {
            erreurs.put("ville", "La ville est obligatoire");
        }
        if (!erreurs.isEmpty()) {
            throw new ValidationException(erreurs);
        }
    }

    private static void texte(Map<String, String> erreurs, String champ, String valeur, int max) {
        if (valeur == null || valeur.isBlank()) {
            erreurs.put(champ, "Ce champ est obligatoire");
        } else if (valeur.length() > max) {
            erreurs.put(champ, "Maximum " + max + " caractères");
        }
    }
}