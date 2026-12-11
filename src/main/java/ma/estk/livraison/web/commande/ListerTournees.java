
package ma.estk.livraison.web.commande;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.domain.Tournee;
import ma.estk.livraison.domain.Ville;
import ma.estk.livraison.service.LivreurService;
import ma.estk.livraison.service.TourneeService;
import ma.estk.livraison.web.Commande;
import ma.estk.livraison.web.Param;
import ma.estk.livraison.web.dto.Mappers;
import ma.estk.livraison.web.dto.TourneeForm;
import ma.estk.livraison.web.dto.TourneeVue;

public class ListerTournees implements Commande {

    private final TourneeService tourneeService;
    private final LivreurService livreurService;

    public ListerTournees(TourneeService tourneeService, LivreurService livreurService) {
        this.tourneeService = tourneeService;
        this.livreurService = livreurService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        TourneeForm saisie = new TourneeForm();
        if (Param.texte(req, "id") != null) {
            long id = Param.identifiant(req, "id");
            saisie = Mappers.versForm(tourneeService.trouver(id));
        }

        List<TourneeVue> tournees = new ArrayList<>();
        for (Tournee t : tourneeService.tous()) {
            tournees.add(Mappers.versVue(t));
        }

        req.setAttribute("tournees", tournees);
        req.setAttribute("livreurs", livreurService.tous());
        req.setAttribute("villes", Ville.values());
        req.setAttribute("saisie", saisie);

        return "tournee/liste";
    }
}
