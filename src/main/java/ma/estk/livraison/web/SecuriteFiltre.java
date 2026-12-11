package ma.estk.livraison.web;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.estk.livraison.domain.UtilisateurSession;

@WebFilter("/app/*")
public class SecuriteFiltre implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
            FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String chemin = req.getPathInfo() == null ? "/" : req.getPathInfo();
        String cle = req.getMethod() + " " + chemin;

        if (chemin.equals("/connexion")) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        UtilisateurSession utilisateur = session == null
                ? null
                : (UtilisateurSession) session.getAttribute(SessionKeys.USER);

        if (utilisateur == null) {
            resp.sendRedirect(req.getContextPath() + "/app/connexion");
            return;
        }

        if (utilisateur.isAdmin()
                || cle.equals("GET /colis")
                || cle.equals("POST /colis/livrer")
                || cle.equals("POST /deconnexion")) {
            chain.doFilter(request, response);
            return;
        }

        resp.sendError(HttpServletResponse.SC_FORBIDDEN);
    }
}