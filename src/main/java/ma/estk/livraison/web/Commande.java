package ma.estk.livraison.web;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface Commande {

    String executer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException;
}