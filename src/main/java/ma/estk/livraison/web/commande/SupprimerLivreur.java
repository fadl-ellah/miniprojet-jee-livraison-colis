package ma.estk.livraison.web.commande;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.domain.ValidationException;
import ma.estk.livraison.service.LivreurService;
import ma.estk.livraison.web.Commande;
import ma.estk.livraison.web.Flash;
import ma.estk.livraison.web.Param;

public class SupprimerLivreur implements Commande {

    private final LivreurService livreurService;

    public SupprimerLivreur(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        long id = Param.identifiant(req, "id");

        try {
            livreurService.supprimer(id);
            Flash.set(req, "Livreur supprimé.");
        } catch (ValidationException e) {
            Flash.setErreur(req, e.erreurs().get("_global"));
        }

        return "redirect:/app/livreurs";
    }
}
