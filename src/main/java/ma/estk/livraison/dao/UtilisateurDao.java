package ma.estk.livraison.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

import ma.estk.livraison.domain.Utilisateur;

public interface UtilisateurDao {

    Optional<Utilisateur> trouverParIdentifiants(Connection cnx, String login, String motDePasse)
            throws SQLException;
}