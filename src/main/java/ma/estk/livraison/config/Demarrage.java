package ma.estk.livraison.config;

import java.util.HashMap;
import java.util.Map;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import ma.estk.livraison.dao.ColisDao;
import ma.estk.livraison.dao.LivreurDao;
import ma.estk.livraison.dao.TourneeDao;
import ma.estk.livraison.dao.UtilisateurDao;

import ma.estk.livraison.dao.impl.ColisDaoJdbc;
import ma.estk.livraison.dao.impl.LivreurDaoJdbc;
import ma.estk.livraison.dao.impl.TourneeDaoJdbc;
import ma.estk.livraison.dao.impl.UtilisateurDaoJdbc;

import ma.estk.livraison.service.AuthService;
import ma.estk.livraison.service.ColisService;
import ma.estk.livraison.service.LivreurService;
import ma.estk.livraison.service.TourneeService;

import ma.estk.livraison.service.impl.AuthServiceImpl;
import ma.estk.livraison.service.impl.ColisServiceImpl;
import ma.estk.livraison.service.impl.LivreurServiceImpl;
import ma.estk.livraison.service.impl.TourneeServiceImpl;

import ma.estk.livraison.web.Commande;

import ma.estk.livraison.web.commande.FormulaireConnexion;
import ma.estk.livraison.web.commande.Connecter;
import ma.estk.livraison.web.commande.Deconnecter;
import ma.estk.livraison.web.commande.AfficherTableauBord;

import ma.estk.livraison.web.commande.ListerColis;
import ma.estk.livraison.web.commande.EnregistrerColis;
import ma.estk.livraison.web.commande.SupprimerColis;
import ma.estk.livraison.web.commande.LivrerColis;

import ma.estk.livraison.web.commande.ListerLivreurs;
import ma.estk.livraison.web.commande.EnregistrerLivreur;
import ma.estk.livraison.web.commande.SupprimerLivreur;

import ma.estk.livraison.web.commande.ListerTournees;
import ma.estk.livraison.web.commande.EnregistrerTournee;
import ma.estk.livraison.web.commande.SupprimerTournee;
import ma.estk.livraison.web.commande.AfficherTournee;
import ma.estk.livraison.web.commande.AffecterColis;

@WebListener
public class Demarrage implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {

        ServletContext ctx = event.getServletContext();

        try {
            InitialContext initialContext = new InitialContext();

            DataSource ds = (DataSource) initialContext.lookup(
                    "java:comp/env/jdbc/livraison");

            // DAO
            ColisDao colisDao = new ColisDaoJdbc();
            UtilisateurDao utilisateurDao = new UtilisateurDaoJdbc();
            LivreurDao livreurDao = new LivreurDaoJdbc();
            TourneeDao tourneeDao = new TourneeDaoJdbc();

            // Services
            ColisService colisService =
                    new ColisServiceImpl(ds, colisDao);

            AuthService authService =
                    new AuthServiceImpl(ds, utilisateurDao);

            LivreurService livreurService =
                    new LivreurServiceImpl(ds, livreurDao, tourneeDao);

            TourneeService tourneeService =
                    new TourneeServiceImpl(
                            ds, tourneeDao, livreurDao, colisDao);

            // Commandes
            Map<String, Commande> commandes = new HashMap<>();

            commandes.put("GET /connexion",
                    new FormulaireConnexion());

            commandes.put("POST /connexion",
                    new Connecter(authService));

            commandes.put("POST /deconnexion",
                    new Deconnecter());

            commandes.put("GET /tableau-bord",
                    new AfficherTableauBord(
                            colisService, tourneeService));

            commandes.put("GET /colis",
                    new ListerColis(colisService));

            commandes.put("POST /colis",
                    new EnregistrerColis(colisService));

            commandes.put("POST /colis/supprimer",
                    new SupprimerColis(colisService));

            commandes.put("POST /colis/livrer",
                    new LivrerColis(colisService));

            commandes.put("GET /livreurs",
                    new ListerLivreurs(livreurService));

            commandes.put("POST /livreurs",
                    new EnregistrerLivreur(livreurService));

            commandes.put("POST /livreurs/supprimer",
                    new SupprimerLivreur(livreurService));

            commandes.put("GET /tournees",
                    new ListerTournees(
                            tourneeService, livreurService));

            commandes.put("POST /tournees",
                    new EnregistrerTournee(
                            tourneeService, livreurService));

            commandes.put("POST /tournees/supprimer",
                    new SupprimerTournee(tourneeService));

            commandes.put("GET /tournees/detail",
                    new AfficherTournee(
                            tourneeService, colisService));

            commandes.put("POST /tournees/affecter",
                    new AffecterColis(tourneeService));

            // Partage des commandes
            ctx.setAttribute("commandes", commandes);

            ctx.log("Application LivraisonColis initialisée.");

        } catch (NamingException e) {

            ctx.log("Erreur lors de l'initialisation de l'application.", e);

            throw new IllegalStateException(
                    "DataSource jdbc/livraison introuvable.", e);
        }
    }
}