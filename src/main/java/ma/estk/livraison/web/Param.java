package ma.estk.livraison.web;

import jakarta.servlet.http.HttpServletRequest;
import ma.estk.livraison.domain.RequeteInvalideException;

public final class Param {

    private Param() {
    }

    public static String texte(HttpServletRequest req, String nom) {
        String valeur = req.getParameter(nom);

        return (valeur == null || valeur.isBlank())
                ? null : valeur.strip();
    }

    public static int entier(HttpServletRequest req, String nom, int defaut) {
        try {
            return Integer.parseInt(req.getParameter(nom));
        } catch (NumberFormatException e) {
            return defaut;
        }
    }

    public static long identifiant(HttpServletRequest req, String nom) {
        try {
            return Long.parseLong(req.getParameter(nom));
        } catch (NumberFormatException e) {
            throw new RequeteInvalideException(
                    "Paramètre « " + nom + " » invalide");
        }
    }
}