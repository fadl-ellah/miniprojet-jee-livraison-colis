package ma.estk.livraison.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import ma.estk.livraison.dao.ColisDao;
import ma.estk.livraison.domain.Colis;
import ma.estk.livraison.domain.Ville;

public class ColisDaoJdbc implements ColisDao {

    private static final String COLONNES =
            "id, numero_suivi, expediteur, destinataire, adresse, ville, livre, tournee_id, date_creation";

    @Override
    public Optional<Colis> trouver(Connection cnx, long id) throws SQLException {
        String sql = "SELECT " + COLONNES + " FROM colis WHERE id = ?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(lire(rs)) : Optional.empty();
            }
        }
    }

    @Override
    public List<Colis> rechercher(Connection cnx, String texte, Boolean livre) throws SQLException {
        String sql = "SELECT " + COLONNES + " FROM colis"
                + " WHERE (numero_suivi LIKE ? OR destinataire LIKE ? OR expediteur LIKE ?)"
                + (livre == null ? "" : " AND livre = ?")
                + " ORDER BY date_creation DESC, id DESC";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            String motif = motif(texte);
            ps.setString(1, motif);
            ps.setString(2, motif);
            ps.setString(3, motif);
            if (livre != null) {
                ps.setBoolean(4, livre);
            }
            return lireTous(ps);
        }
    }

    @Override
    public boolean numeroExiste(Connection cnx, String numeroSuivi, Long idAExclure) throws SQLException {
        String sql = "SELECT 1 FROM colis WHERE numero_suivi = ?"
                + (idAExclure == null ? "" : " AND id <> ?");
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, numeroSuivi);
            if (idAExclure != null) {
                ps.setLong(2, idAExclure);
            }
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public long ajouter(Connection cnx, Colis colis) throws SQLException {
        String sql = "INSERT INTO colis (numero_suivi, expediteur, destinataire, adresse, ville)"
                + " VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, colis.getNumeroSuivi());
            ps.setString(2, colis.getExpediteur());
            ps.setString(3, colis.getDestinataire());
            ps.setString(4, colis.getAdresse());
            ps.setString(5, colis.getVille().name());
            ps.executeUpdate();
            try (ResultSet cles = ps.getGeneratedKeys()) {
                cles.next();
                return cles.getLong(1);
            }
        }
    }

    @Override
    public boolean modifier(Connection cnx, Colis colis) throws SQLException {
        String sql = "UPDATE colis SET numero_suivi = ?, expediteur = ?, destinataire = ?,"
                + " adresse = ?, ville = ? WHERE id = ? AND livre = FALSE";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, colis.getNumeroSuivi());
            ps.setString(2, colis.getExpediteur());
            ps.setString(3, colis.getDestinataire());
            ps.setString(4, colis.getAdresse());
            ps.setString(5, colis.getVille().name());
            ps.setLong(6, colis.getId());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean supprimer(Connection cnx, long id) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement("DELETE FROM colis WHERE id = ?")) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean marquerLivre(Connection cnx, long id) throws SQLException {
        String sql = "UPDATE colis SET livre = TRUE"
                + " WHERE id = ? AND livre = FALSE AND tournee_id IS NOT NULL";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Colis> parTournee(Connection cnx, long tourneeId) throws SQLException {
        String sql = "SELECT " + COLONNES + " FROM colis WHERE tournee_id = ? ORDER BY id";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setLong(1, tourneeId);
            return lireTous(ps);
        }
    }

    @Override
    public List<Colis> disponibles(Connection cnx, Ville ville) throws SQLException {
        String sql = "SELECT " + COLONNES + " FROM colis"
                + " WHERE tournee_id IS NULL AND livre = FALSE AND ville = ?"
                + " ORDER BY date_creation, id";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setString(1, ville.name());
            return lireTous(ps);
        }
    }

    @Override
    public long compterParTournee(Connection cnx, long tourneeId) throws SQLException {
        return compter(cnx, "SELECT COUNT(*) FROM colis WHERE tournee_id = ?", tourneeId);
    }

    @Override
    public long compterLivresParTournee(Connection cnx, long tourneeId) throws SQLException {
        return compter(cnx, "SELECT COUNT(*) FROM colis WHERE tournee_id = ? AND livre = TRUE", tourneeId);
    }

    @Override
    public boolean affecter(Connection cnx, long colisId, long tourneeId) throws SQLException {
        String sql = "UPDATE colis SET tournee_id = ?"
                + " WHERE id = ? AND tournee_id IS NULL AND livre = FALSE"
                + " AND ville = (SELECT ville FROM tournee WHERE id = ?)";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setLong(1, tourneeId);
            ps.setLong(2, colisId);
            ps.setLong(3, tourneeId);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public void detacherDeLaTournee(Connection cnx, long tourneeId) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement("UPDATE colis SET tournee_id = NULL WHERE tournee_id = ?")) {
            ps.setLong(1, tourneeId);
            ps.executeUpdate();
        }
    }

    @Override
    public Map<String, Long> statistiques(Connection cnx) throws SQLException {
        String sql = "SELECT COUNT(*) AS total,"
                + " COALESCE(SUM(livre), 0) AS livres,"
                + " COALESCE(SUM(livre = FALSE AND tournee_id IS NOT NULL), 0) AS en_cours,"
                + " COALESCE(SUM(livre = FALSE AND tournee_id IS NULL), 0) AS en_attente"
                + " FROM colis";
        try (PreparedStatement ps = cnx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            Map<String, Long> stats = new LinkedHashMap<>();
            stats.put("total", rs.getLong("total"));
            stats.put("livres", rs.getLong("livres"));
            stats.put("enCours", rs.getLong("en_cours"));
            stats.put("enAttente", rs.getLong("en_attente"));
            return stats;
        }
    }

    @Override
    public List<Colis> recents(Connection cnx, int limite) throws SQLException {
        String sql = "SELECT " + COLONNES + " FROM colis ORDER BY date_creation DESC, id DESC LIMIT ?";
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setInt(1, limite);
            return lireTous(ps);
        }
    }

    private static long compter(Connection cnx, String sql, long tourneeId) throws SQLException {
        try (PreparedStatement ps = cnx.prepareStatement(sql)) {
            ps.setLong(1, tourneeId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getLong(1);
            }
        }
    }

    private static List<Colis> lireTous(PreparedStatement ps) throws SQLException {
        List<Colis> liste = new ArrayList<>();
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                liste.add(lire(rs));
            }
        }
        return liste;
    }

    private static String motif(String texte) {
        if (texte == null) {
            return "%";
        }
        return "%" + texte.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_") + "%";
    }

    private static Colis lire(ResultSet rs) throws SQLException {
        return new Colis(
                rs.getLong("id"),
                rs.getString("numero_suivi"),
                rs.getString("expediteur"),
                rs.getString("destinataire"),
                rs.getString("adresse"),
                Ville.valueOf(rs.getString("ville")),
                rs.getBoolean("livre"),
                rs.getObject("tournee_id", Long.class),
                rs.getObject("date_creation", LocalDateTime.class));
    }
}