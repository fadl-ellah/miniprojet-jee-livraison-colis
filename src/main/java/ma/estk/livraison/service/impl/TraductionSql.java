package ma.estk.livraison.service.impl;

import java.sql.SQLException;
import java.util.Map;

import ma.estk.livraison.domain.AccesDonneesException;
import ma.estk.livraison.domain.ValidationException;

public final class TraductionSql {

    private TraductionSql() {
    }

    public static RuntimeException traduire(SQLException ex) {
        String etat = ex.getSQLState();
        if (etat != null && etat.startsWith("23")) {
            return new ValidationException(Map.of("_global", "Donnée en doublon ou référence invalide"), ex);
        }
        return new AccesDonneesException("Erreur d'accès aux données", ex);
    }
}