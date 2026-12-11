
package ma.estk.livraison.web.commande;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.domain.ValidationException;
import ma.estk.livraison.service.TourneeService;
import ma.estk.livraison.web.Commande;
import ma.estk.livraison.web.Flash;
import ma.estk.livraison.web.Param;

public class SupprimerTournee implements Commande {

    private final TourneeService tourneeService;

    public SupprimerTournee(TourneeService tourneeService) {
        this.tourneeService = tourneeService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        long id = Param.identifiant(req, "id");

        try {
            tourneeService.supprimer(id);
            Flash.set(req, "Tournée supprimée.");
        } catch (ValidationException e) {
            Flash.setErreur(req, e.erreurs().get("_global"));
        }

        return "redirect:/app/tournees";
    }
}
