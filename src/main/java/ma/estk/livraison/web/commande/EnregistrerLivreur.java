package ma.estk.livraison.web.commande;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.domain.Livreur;
import ma.estk.livraison.domain.ValidationException;
import ma.estk.livraison.service.LivreurService;
import ma.estk.livraison.web.Commande;
import ma.estk.livraison.web.Flash;
import ma.estk.livraison.web.Param;
import ma.estk.livraison.web.dto.LivreurForm;
import ma.estk.livraison.web.dto.Mappers;

public class EnregistrerLivreur implements Commande {

    private final LivreurService livreurService;

    public EnregistrerLivreur(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        LivreurForm form = new LivreurForm();
        form.setId(Param.texte(req, "id"));
        form.setNom(Param.texte(req, "nom"));
        form.setTelephone(Param.texte(req, "telephone"));
        try {
            Livreur livreur = Mappers.versLivreur(form);
            boolean creation = livreur.getId() == null;
            livreurService.enregistrer(livreur);
            Flash.set(req, creation ? "Livreur ajouté" : "Livreur modifié");
            return "redirect:/app/livreurs";
        } catch (ValidationException e) {
            req.setAttribute("erreurs", e.erreurs());
            req.setAttribute("saisie", form);
            req.setAttribute("livreurs", livreurService.tous());
            return "livreur/liste";
        }
    }
}
