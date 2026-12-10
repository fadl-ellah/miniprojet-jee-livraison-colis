package ma.estk.livraison.service.impl;

import java.sql.SQLException;
import java.util.Map;

import ma.estk.livraison.domain.AccesDonneesException;
import ma.estk.livraison.domain.ValidationException;

final class TraductionSql {

    static final String GLOBAL = "_global";

    private TraductionSql() { }

    static RuntimeException traduire(SQLException ex) {
        String etat = ex.getSQLState();
        if (etat != null && etat.startsWith("23")) {
            return new ValidationException(Map.of(GLOBAL, "Donnée en doublon ou référence invalide"), ex);
        }
        return new AccesDonneesException("Erreur d'accès aux données", ex);
    }

    static ValidationException erreur(String champ, String message) {
        return new ValidationException(Map.of(champ, message));
    }

    static ValidationException globale(String message) {
        return erreur(GLOBAL, message);
    }
}
