package ma.estk.livraison.web.commande;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.estk.livraison.domain.UtilisateurSession;
import ma.estk.livraison.domain.ValidationException;
import ma.estk.livraison.service.AuthService;
import ma.estk.livraison.web.Commande;
import ma.estk.livraison.web.Param;
import ma.estk.livraison.web.SessionKeys;

public class Connecter implements Commande {

    private final AuthService authService;

    public Connecter(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String login = Param.texte(req, "login");
        String motDePasse = req.getParameter("motDePasse");
        try {
            UtilisateurSession utilisateur = authService.authentifier(login, motDePasse);
            HttpSession session = req.getSession();
            req.changeSessionId();
            session.setAttribute(SessionKeys.USER, utilisateur);
            return utilisateur.isAdmin()
                    ? "redirect:/app/tableau-bord"
                    : "redirect:/app/colis";
        } catch (ValidationException e) {
            req.setAttribute("erreurs", e.erreurs());
            return "connexion";
        }
    }
}
