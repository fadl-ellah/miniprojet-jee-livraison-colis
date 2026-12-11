
package ma.estk.livraison.web.commande;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.domain.Colis;
import ma.estk.livraison.domain.Tournee;
import ma.estk.livraison.service.ColisService;
import ma.estk.livraison.service.TourneeService;
import ma.estk.livraison.web.Commande;
import ma.estk.livraison.web.Param;
import ma.estk.livraison.web.dto.ColisVue;
import ma.estk.livraison.web.dto.Mappers;

public class AfficherTournee implements Commande {

    private final TourneeService tourneeService;
    private final ColisService colisService;

    public AfficherTournee(TourneeService tourneeService, ColisService colisService) {
        this.tourneeService = tourneeService;
        this.colisService = colisService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        long id = Param.identifiant(req, "id");
        Tournee tournee = tourneeService.trouver(id);

        List<ColisVue> colisTournee = new ArrayList<>();
        for (Colis c : colisService.colisDeLaTournee(id)) {
            colisTournee.add(Mappers.versVue(c));
        }

        List<ColisVue> disponibles = new ArrayList<>();
        for (Colis c : colisService.colisDisponibles(tournee.getVille())) {
            disponibles.add(Mappers.versVue(c));
        }

        req.setAttribute("tournee", Mappers.versVue(tournee));
        req.setAttribute("colisTournee", colisTournee);
        req.setAttribute("disponibles", disponibles);

        return "tournee/detail";
    }
}
