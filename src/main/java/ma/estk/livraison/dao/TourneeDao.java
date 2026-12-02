package ma.estk.livraison.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import ma.estk.livraison.domain.Tournee;

public interface TourneeDao {

    Optional<Tournee> trouver(Connection cnx, long id) throws SQLException;

    List<Tournee> tous(Connection cnx) throws SQLException;

    long ajouter(Connection cnx, Tournee tournee) throws SQLException;

    boolean modifier(Connection cnx, Tournee tournee) throws SQLException;

    boolean supprimer(Connection cnx, long id) throws SQLException;

    long compterParLivreur(Connection cnx, long livreurId) throws SQLException;

    long compterAujourdhui(Connection cnx) throws SQLException;
}