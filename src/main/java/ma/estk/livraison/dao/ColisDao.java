package ma.estk.livraison.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import ma.estk.livraison.domain.Colis;
import ma.estk.livraison.domain.Ville;


public interface ColisDao {

    Optional<Colis> trouver(Connection cnx, long id) throws SQLException;

    List<Colis> rechercher(Connection cnx, String texte, Boolean livre) throws SQLException;

    boolean numeroExiste(Connection cnx, String numeroSuivi, Long idAExclure) throws SQLException;

    long ajouter(Connection cnx, Colis colis) throws SQLException;

    boolean modifier(Connection cnx, Colis colis) throws SQLException;

    boolean supprimer(Connection cnx, long id) throws SQLException;

    boolean marquerLivre(Connection cnx, long id) throws SQLException;

    List<Colis> parTournee(Connection cnx, long tourneeId) throws SQLException;

    List<Colis> disponibles(Connection cnx, Ville ville) throws SQLException;

    long compterParTournee(Connection cnx, long tourneeId) throws SQLException;

    long compterLivresParTournee(Connection cnx, long tourneeId) throws SQLException;

    boolean affecter(Connection cnx, long colisId, long tourneeId) throws SQLException;

    void detacherDeLaTournee(Connection cnx, long tourneeId) throws SQLException;

    Map<String, Long> statistiques(Connection cnx) throws SQLException;

    List<Colis> recents(Connection cnx, int limite) throws SQLException;
}