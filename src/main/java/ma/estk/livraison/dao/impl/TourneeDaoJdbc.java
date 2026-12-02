package ma.estk.livraison.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ma.estk.livraison.dao.TourneeDao;
import ma.estk.livraison.domain.Tournee;
import ma.estk.livraison.domain.Ville;

public class TourneeDaoJdbc implements TourneeDao {

    private static final String SELECT_TOURNEE =
            "SELECT t.id, t.date_tournee, t.ville, t.livreur_id, l.nom AS livreur_nom,"
          + " (SELECT COUNT(*) FROM colis c WHERE c.tournee_id = t.id) AS nb"
          + " FROM tournee t JOIN livreur l ON l.id = t.livreur_id";

    @Override
    public Optional<Tournee> trouver(Connection cnx, long id) throws SQLException {
        String sql = SELECT_TOURNEE + " WHERE t.id = ?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(lire(rs)) : Optional.empty();
            }
        }
    }

    @Override
    public List<Tournee> tous(Connection cnx) throws SQLException {
        String sql = SELECT_TOURNEE + " ORDER BY t.date_tournee DESC, t.id DESC";
        try (PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Tournee> liste = new ArrayList<>();
            while (rs.next()) {
                liste.add(lire(rs));
            }
            return liste;
        }
    }

    @Override
    public long ajouter(Connection cnx, Tournee tournee) throws SQLException {
        String sql = "INSERT INTO tournee (date_tournee, ville, livreur_id) VALUES (?, ?, ?)";
        try (PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setObject(1, tournee.getDate());
            ps.setString(2, tournee.getVille().name());
            ps.setLong(3, tournee.getLivreurId());
            ps.executeUpdate();
            try (ResultSet cles = ps.getGeneratedKeys()) {
                cles.next();
                return cles.getLong(1);
            }
        }
    }

    @Override
    public boolean modifier(Connection cnx, Tournee tournee) throws SQLException {
        String sql = "UPDATE tournee SET date_tournee = ?, ville = ?, livreur_id = ? WHERE id = ?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setObject(1, tournee.getDate());
            ps.setString(2, tournee.getVille().name());
            ps.setLong(3, tournee.getLivreurId());
            ps.setLong(4, tournee.getId());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean supprimer(Connection cnx, long id) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement("DELETE FROM tournee WHERE id = ?")) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public long compterParLivreur(Connection cnx, long livreurId) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement("SELECT COUNT(*) FROM tournee WHERE livreur_id = ?")) {
            ps.setLong(1, livreurId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getLong(1);
            }
        }
    }

    @Override
    public long compterAujourdhui(Connection cnx) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement("SELECT COUNT(*) FROM tournee WHERE date_tournee = CURDATE()");
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getLong(1);
        }
    }

    private static Tournee lire(ResultSet rs) throws SQLException {
        Tournee t = new Tournee();
        t.setId(rs.getLong("id"));
        t.setDate(rs.getObject("date_tournee", LocalDate.class));
        t.setVille(Ville.valueOf(rs.getString("ville")));
        t.setLivreurId(rs.getLong("livreur_id"));
        t.setLivreurNom(rs.getString("livreur_nom"));
        t.setNombreColis(rs.getLong("nb"));
        return t;
    }
}