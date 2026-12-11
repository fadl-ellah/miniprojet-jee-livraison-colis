package ma.estk.livraison.web.commande;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.service.ColisService;
import ma.estk.livraison.service.TourneeService;
import ma.estk.livraison.web.Commande;

public class AfficherTableauBord implements Commande {

    private final ColisService colisService;
    private final TourneeService tourneeService;

    public AfficherTableauBord(
            ColisService colisService,
            TourneeService tourneeService) {

        this.colisService = colisService;
        this.tourneeService = tourneeService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        return "tableau-bord";
    }
}