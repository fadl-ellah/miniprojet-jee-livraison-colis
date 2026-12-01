package ma.estk.livraison.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import ma.estk.livraison.dao.UtilisateurDao;
import ma.estk.livraison.domain.Role;
import ma.estk.livraison.domain.Utilisateur;

public class UtilisateurDaoJdbc implements UtilisateurDao {

    @Override
    public Optional<Utilisateur> trouverParIdentifiants(Connection cnx, String login, String motDePasse)
            throws SQLException {
        String sql = "SELECT id, nom_utilisateur, role FROM utilisateur"
                + " WHERE nom_utilisateur = ? AND mot_de_passe_hash = SHA2(CONCAT(sel, ?), 256)";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setString(2, motDePasse);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(lire(rs)) : Optional.empty();
            }
        }
    }

    private static Utilisateur lire(ResultSet rs) throws SQLException {
        return new Utilisateur(
                rs.getLong("id"),
                rs.getString("nom_utilisateur"),
                Role.valueOf(rs.getString("role")));
    }
}