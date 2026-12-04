package ma.estk.livraison.service.impl;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import ma.estk.livraison.dao.UtilisateurDao;
import ma.estk.livraison.domain.Utilisateur;
import ma.estk.livraison.domain.UtilisateurSession;
import ma.estk.livraison.service.AuthService;

public class AuthServiceImpl implements AuthService {

    private static final String MESSAGE_ECHEC = "Nom d'utilisateur ou mot de passe incorrect";

    private final DataSource ds;
    private final UtilisateurDao utilisateurs;

    public AuthServiceImpl(DataSource ds, UtilisateurDao utilisateurs) {
        this.ds = ds;
        this.utilisateurs = utilisateurs;
    }

    @Override
    public UtilisateurSession authentifier(String login, String motDePasse) {
        if (login == null || login.isBlank() || motDePasse == null || motDePasse.isEmpty()) {
            throw TraductionSql.globale(MESSAGE_ECHEC);
        }
        try (Connection cnx = ds.getConnection()) {
            Utilisateur u = utilisateurs.trouverParIdentifiants(cnx, login, motDePasse)
                    .orElseThrow(() -> TraductionSql.globale(MESSAGE_ECHEC));
            return new UtilisateurSession(u.getId(), u.getNomUtilisateur(), u.getRole());
        } catch (SQLException ex) {
            throw TraductionSql.traduire(ex);
        }
    }
}