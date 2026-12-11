package ma.estk.livraison.web.commande;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.service.LivreurService;
import ma.estk.livraison.web.Commande;
import ma.estk.livraison.web.Param;
import ma.estk.livraison.web.dto.LivreurForm;
import ma.estk.livraison.web.dto.Mappers;

public class ListerLivreurs implements Commande {

    private final LivreurService livreurService;

    public ListerLivreurs(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        LivreurForm saisie = new LivreurForm();
        if (Param.texte(req, "id") != null) {
            saisie = Mappers.versForm(livreurService.trouver(Param.identifiant(req, "id")));
        }
        req.setAttribute("livreurs", livreurService.tous());
        req.setAttribute("saisie", saisie);
        return "livreur/liste";
    }
}
