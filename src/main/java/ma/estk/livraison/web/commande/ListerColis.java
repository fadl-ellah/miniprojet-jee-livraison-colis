
package ma.estk.livraison.web.commande;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.domain.Colis;
import ma.estk.livraison.domain.Ville;
import ma.estk.livraison.service.ColisService;
import ma.estk.livraison.web.Commande;
import ma.estk.livraison.web.Param;
import ma.estk.livraison.web.dto.ColisForm;
import ma.estk.livraison.web.dto.ColisVue;
import ma.estk.livraison.web.dto.Mappers;

public class ListerColis implements Commande {

    private final ColisService colisService;

    public ListerColis(ColisService colisService) {
        this.colisService = colisService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String q = Param.texte(req, "q");
        String livreParam = Param.texte(req, "livre");

        Boolean livre = null;
        if ("true".equals(livreParam)) {
            livre = Boolean.TRUE;
        } else if ("false".equals(livreParam)) {
            livre = Boolean.FALSE;
        }

        ColisForm saisie = new ColisForm();
        if (Param.texte(req, "id") != null) {
            long id = Param.identifiant(req, "id");
            saisie = Mappers.versForm(colisService.trouver(id));
        }

        List<ColisVue> colis = new ArrayList<>();
        for (Colis c : colisService.rechercher(q, livre)) {
            colis.add(Mappers.versVue(c));
        }

        req.setAttribute("colis", colis);
        req.setAttribute("villes", Ville.values());
        req.setAttribute("saisie", saisie);
        req.setAttribute("q", q);
        req.setAttribute("livre", livreParam);

        return "colis/liste";
    }
}
