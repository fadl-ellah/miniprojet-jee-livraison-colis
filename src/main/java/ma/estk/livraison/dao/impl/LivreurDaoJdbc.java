package ma.estk.livraison.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ma.estk.livraison.dao.LivreurDao;
import ma.estk.livraison.domain.Livreur;

public class LivreurDaoJdbc implements LivreurDao {

    @Override
    public Optional<Livreur> trouver(Connection cnx, long id) throws SQLException {
        String sql = "SELECT id, nom, telephone FROM livreur WHERE id = ?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(lire(rs)) : Optional.empty();
            }
        }
    }

    @Override
    public List<Livreur> tous(Connection cnx) throws SQLException {
        String sql = "SELECT id, nom, telephone FROM livreur ORDER BY nom, id";
        try (PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Livreur> liste = new ArrayList<>();
            while (rs.next()) {
                liste.add(lire(rs));
            }
            return liste;
        }
    }

    @Override
    public long ajouter(Connection cnx, Livreur livreur) throws SQLException {
        String sql = "INSERT INTO livreur (nom, telephone) VALUES (?, ?)";
        try (PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, livreur.getNom());
            ps.setString(2, livreur.getTelephone());
            ps.executeUpdate();
            try (ResultSet cles = ps.getGeneratedKeys()) {
                cles.next();
                return cles.getLong(1);
            }
        }
    }

    @Override
    public boolean modifier(Connection cnx, Livreur livreur) throws SQLException {
        String sql = "UPDATE livreur SET nom = ?, telephone = ? WHERE id = ?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, livreur.getNom());
            ps.setString(2, livreur.getTelephone());
            ps.setLong(3, livreur.getId());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean supprimer(Connection cnx, long id) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement("DELETE FROM livreur WHERE id = ?")) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private static Livreur lire(ResultSet rs) throws SQLException {
        return new Livreur(rs.getLong("id"), rs.getString("nom"), rs.getString("telephone"));
    }
}