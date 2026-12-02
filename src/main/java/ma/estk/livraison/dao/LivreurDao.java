package ma.estk.livraison.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import ma.estk.livraison.domain.Livreur;

public interface LivreurDao {

    Optional<Livreur> trouver(Connection cnx, long id) throws SQLException;

    List<Livreur> tous(Connection cnx) throws SQLException;

    long ajouter(Connection cnx, Livreur livreur) throws SQLException;

    boolean modifier(Connection cnx, Livreur livreur) throws SQLException;

    boolean supprimer(Connection cnx, long id) throws SQLException;
}