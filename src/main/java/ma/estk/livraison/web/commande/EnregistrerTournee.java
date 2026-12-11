
package ma.estk.livraison.web.commande;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.domain.Tournee;
import ma.estk.livraison.domain.ValidationException;
import ma.estk.livraison.domain.Ville;
import ma.estk.livraison.service.LivreurService;
import ma.estk.livraison.service.TourneeService;
import ma.estk.livraison.web.Commande;
import ma.estk.livraison.web.Flash;
import ma.estk.livraison.web.Param;
import ma.estk.livraison.web.dto.Mappers;
import ma.estk.livraison.web.dto.TourneeForm;
import ma.estk.livraison.web.dto.TourneeVue;

public class EnregistrerTournee implements Commande {

    private final TourneeService tourneeService;
    private final LivreurService livreurService;

    public EnregistrerTournee(TourneeService tourneeService, LivreurService livreurService) {
        this.tourneeService = tourneeService;
        this.livreurService = livreurService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        TourneeForm saisie = new TourneeForm();
        saisie.setId(Param.texte(req, "id"));
        saisie.setDate(Param.texte(req, "date"));
        saisie.setVille(Param.texte(req, "ville"));
        saisie.setLivreurId(Param.texte(req, "livreurId"));

        try {
            tourneeService.enregistrer(Mappers.versTournee(saisie));
            Flash.set(req, "Tournée enregistrée avec succès.");
            return "redirect:/app/tournees";

        } catch (ValidationException e) {
            List<TourneeVue> tournees = new ArrayList<>();
            for (Tournee t : tourneeService.tous()) {
                tournees.add(Mappers.versVue(t));
            }
            req.setAttribute("erreurs", e.erreurs());
            req.setAttribute("saisie", saisie);
            req.setAttribute("tournees", tournees);
            req.setAttribute("livreurs", livreurService.tous());
            req.setAttribute("villes", Ville.values());
            return "tournee/liste";
        }
    }
}
