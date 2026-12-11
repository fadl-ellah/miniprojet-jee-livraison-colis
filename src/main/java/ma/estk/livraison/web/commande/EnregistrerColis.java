package ma.estk.livraison.web.commande;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.domain.Colis;
import ma.estk.livraison.domain.ValidationException;
import ma.estk.livraison.domain.Ville;
import ma.estk.livraison.service.ColisService;
import ma.estk.livraison.web.Commande;
import ma.estk.livraison.web.Flash;
import ma.estk.livraison.web.Param;
import ma.estk.livraison.web.dto.ColisForm;
import ma.estk.livraison.web.dto.ColisVue;
import ma.estk.livraison.web.dto.Mappers;

public class EnregistrerColis implements Commande {

    private final ColisService colisService;

    public EnregistrerColis(ColisService colisService) {
        this.colisService = colisService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        ColisForm saisie = new ColisForm();
        saisie.setId(Param.texte(req, "id"));
        saisie.setNumeroSuivi(Param.texte(req, "numeroSuivi"));
        saisie.setExpediteur(Param.texte(req, "expediteur"));
        saisie.setDestinataire(Param.texte(req, "destinataire"));
        saisie.setAdresse(Param.texte(req, "adresse"));
        saisie.setVille(Param.texte(req, "ville"));

        try {
            colisService.enregistrer(Mappers.versColis(saisie));
            Flash.set(req, "Colis enregistré avec succès.");
            return "redirect:/app/colis";

        } catch (ValidationException e) {
            List<ColisVue> colis = new ArrayList<>();
            for (Colis c : colisService.rechercher(null, null)) {
                colis.add(Mappers.versVue(c));
            }
            req.setAttribute("erreurs", e.erreurs());
            req.setAttribute("saisie", saisie);
            req.setAttribute("colis", colis);
            req.setAttribute("villes", Ville.values());
            return "colis/liste";
        }
    }
}