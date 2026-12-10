package ma.estk.livraison.web;

import java.io.IOException;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.domain.AccesDonneesException;
import ma.estk.livraison.domain.IntrouvableException;
import ma.estk.livraison.domain.RequeteInvalideException;

@WebServlet(urlPatterns = "/app/*", loadOnStartup = 1)
public class FrontServlet extends HttpServlet {

    private Map<String, Commande> commandes;

    @Override
    @SuppressWarnings("unchecked")
    public void init() throws ServletException {

        commandes = (Map<String, Commande>)
                getServletContext().getAttribute("commandes");

        if (commandes == null) {
            throw new ServletException(
                    "Application non initialisée (Demarrage absent)");
        }
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String chemin = req.getPathInfo() == null
                ? "/" : req.getPathInfo();

        String cle = req.getMethod() + " " + chemin;

        Commande commande = commandes.get(cle);

        if (commande == null) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        try {
            String resultat = commande.executer(req, resp);

            if (resultat == null) {
                return;
            }

            if (resultat.startsWith("redirect:")) {

                resp.sendRedirect(req.getContextPath()
                        + resultat.substring("redirect:".length()));

            } else {

                Flash.exposer(req);

                req.getRequestDispatcher(
                        "/WEB-INF/vues/" + resultat + ".jsp")
                        .forward(req, resp);
            }

        } catch (IntrouvableException e) {

            resp.sendError(HttpServletResponse.SC_NOT_FOUND, e.getMessage());

        } catch (RequeteInvalideException e) {

            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, e.getMessage());

        } catch (AccesDonneesException e) {

            log("Erreur base de données sur " + req.getRequestURI(), e);

            resp.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}