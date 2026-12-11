
package ma.estk.livraison.web.commande;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.domain.ValidationException;
import ma.estk.livraison.service.ColisService;
import ma.estk.livraison.web.Commande;
import ma.estk.livraison.web.Flash;
import ma.estk.livraison.web.Param;

public class LivrerColis implements Commande {

    private final ColisService colisService;

    public LivrerColis(ColisService colisService) {
        this.colisService = colisService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        long id = Param.identifiant(req, "id");

        try {
            colisService.marquerLivre(id);
            Flash.set(req, "Colis marqué comme livré.");
        } catch (ValidationException e) {
            Flash.setErreur(req, e.erreurs().get("_global"));
        }

        return "redirect:/app/colis";
    }
}
