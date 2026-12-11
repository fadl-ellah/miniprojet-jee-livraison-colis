package ma.estk.livraison.web.commande;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.livraison.service.LivreurService;
import ma.estk.livraison.web.Commande;

public class EnregistrerLivreur implements Commande {

    private final LivreurService livreurService;

    public EnregistrerLivreur(LivreurService livreurService) {
        this.livreurService = livreurService;
    }

    @Override
    public String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        return "redirect:/app/livreurs";
    }
}