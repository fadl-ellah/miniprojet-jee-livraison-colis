package ma.estk.livraison.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public final class Flash {

    private static final String CLE = "flash";
    private static final String CLE_ERREUR = "flashErreur";

    private Flash() {
    }

    public static void set(HttpServletRequest req, String message) {
        req.getSession().setAttribute(CLE, message);
    }

    public static void setErreur(HttpServletRequest req, String message) {
        req.getSession().setAttribute(CLE_ERREUR, message);
    }

    public static void exposer(HttpServletRequest req) {
        HttpSession session = req.getSession(false);

        if (session != null) {
            Object message = session.getAttribute(CLE);
            Object erreur = session.getAttribute(CLE_ERREUR);

            if (message != null) {
                req.setAttribute(CLE, message);
                session.removeAttribute(CLE);
            }

            if (erreur != null) {
                req.setAttribute(CLE_ERREUR, erreur);
                session.removeAttribute(CLE_ERREUR);
            }
        }
    }
}