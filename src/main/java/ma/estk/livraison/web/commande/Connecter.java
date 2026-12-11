package ma.estk.livraison.web.commande;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.service.AuthService;
import ma.estk.livraison.domain.UtilisateurSession;
import ma.estk.livraison.web.Commande;
import ma.estk.livraison.web.Flash;
import ma.estk.livraison.web.SessionKeys;

public class Connecter implements Commande {

    private final AuthService authService;

    public Connecter(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String login = req.getParameter("login");
        String motDePasse = req.getParameter("motDePasse");

        if (login == null || motDePasse == null
                || login.trim().isEmpty() || motDePasse.isEmpty()) {

            Flash.setErreur(req, "Veuillez remplir tous les champs.");
            return "connexion";
        }

        UtilisateurSession utilisateur =
                authService.authentifier(login.trim(), motDePasse);

        if (utilisateur == null) {
            Flash.setErreur(req, "Login ou mot de passe incorrect.");
            return "connexion";
        }

        req.getSession().setAttribute(SessionKeys.USER, utilisateur);

        return "redirect:/app/tableau-bord";
    }
}