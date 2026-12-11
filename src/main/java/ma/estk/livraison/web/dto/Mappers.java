package ma.estk.livraison.web.dto;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import ma.estk.livraison.domain.Colis;
import ma.estk.livraison.domain.Livreur;
import ma.estk.livraison.domain.RequeteInvalideException;
import ma.estk.livraison.domain.Tournee;
import ma.estk.livraison.domain.ValidationException;
import ma.estk.livraison.domain.Ville;

public final class Mappers {

    private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMAT_DATE_HEURE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private Mappers() { }

   

    public static Livreur versLivreur(LivreurForm form) {
        Livreur livreur = new Livreur();
        livreur.setId(lireId(form.getId()));
        livreur.setNom(form.getNom());
        livreur.setTelephone(form.getTelephone());
        return livreur;
    }

    public static LivreurForm versForm(Livreur livreur) {
        LivreurForm form = new LivreurForm();
        form.setId(livreur.getId() == null ? null : String.valueOf(livreur.getId()));
        form.setNom(livreur.getNom());
        form.setTelephone(livreur.getTelephone());
        return form;
    }

   

    public static Tournee versTournee(TourneeForm form) {
        Map<String, String> erreurs = new LinkedHashMap<>();
        Tournee tournee = new Tournee();
        tournee.setId(lireId(form.getId()));
        tournee.setDate(lireDate(form.getDate(), erreurs));
        tournee.setVille(lireVille(form.getVille(), erreurs));
        tournee.setLivreurId(lireLivreurId(form.getLivreurId(), erreurs));
        if (!erreurs.isEmpty()) {
            throw new ValidationException(erreurs);
        }
        return tournee;
    }

    public static TourneeForm versForm(Tournee tournee) {
        TourneeForm form = new TourneeForm();
        form.setId(tournee.getId() == null ? null : String.valueOf(tournee.getId()));
        form.setDate(tournee.getDate() == null ? null : tournee.getDate().toString());
        form.setVille(tournee.getVille() == null ? null : tournee.getVille().name());
        form.setLivreurId(String.valueOf(tournee.getLivreurId()));
        return form;
    }

    public static TourneeVue versVue(Tournee tournee) {
        TourneeVue vue = new TourneeVue();
        vue.setId(tournee.getId());
        vue.setDate(tournee.getDate() == null ? "" : tournee.getDate().format(FORMAT_DATE));
        vue.setVille(tournee.getVille() == null ? "" : tournee.getVille().getLibelle());
        vue.setLivreurNom(tournee.getLivreurNom());
        vue.setNombreColis(tournee.getNombreColis());
        vue.setCapacite(tournee.getNombreColis() + " / " + Tournee.CAPACITE_MAX);
        return vue;
    }

    public static List<TourneeVue> versVuesTournees(List<Tournee> tournees) {
        List<TourneeVue> vues = new ArrayList<>();
        for (Tournee tournee : tournees) {
            vues.add(versVue(tournee));
        }
        return vues;
    }

    

    public static Colis versColis(ColisForm form) {
        Map<String, String> erreurs = new LinkedHashMap<>();
        Colis colis = new Colis();
        colis.setId(lireId(form.getId()));
        colis.setNumeroSuivi(form.getNumeroSuivi());
        colis.setExpediteur(form.getExpediteur());
        colis.setDestinataire(form.getDestinataire());
        colis.setAdresse(form.getAdresse());
        colis.setVille(lireVille(form.getVille(), erreurs));
        if (!erreurs.isEmpty()) {
            throw new ValidationException(erreurs);
        }
        return colis;
    }

    public static ColisForm versForm(Colis colis) {
        ColisForm form = new ColisForm();
        form.setId(colis.getId() == null ? null : String.valueOf(colis.getId()));
        form.setNumeroSuivi(colis.getNumeroSuivi());
        form.setExpediteur(colis.getExpediteur());
        form.setDestinataire(colis.getDestinataire());
        form.setAdresse(colis.getAdresse());
        form.setVille(colis.getVille() == null ? null : colis.getVille().name());
        return form;
    }

    public static ColisVue versVue(Colis colis) {
        ColisVue vue = new ColisVue();
        vue.setId(colis.getId());
        vue.setNumeroSuivi(colis.getNumeroSuivi());
        vue.setExpediteur(colis.getExpediteur());
        vue.setDestinataire(colis.getDestinataire());
        vue.setAdresse(colis.getAdresse());
        vue.setVille(colis.getVille() == null ? "" : colis.getVille().getLibelle());
        vue.setStatut(statut(colis));
        vue.setTournee(colis.getTourneeId() == null ? "—" : String.valueOf(colis.getTourneeId()));
        vue.setDateCreation(colis.getDateCreation() == null ? "" : colis.getDateCreation().format(FORMAT_DATE_HEURE));
        vue.setModifiable(!colis.isLivre());
        vue.setLivrable(!colis.isLivre() && colis.getTourneeId() != null);
        return vue;
    }

    public static List<ColisVue> versVuesColis(List<Colis> colis) {
        List<ColisVue> vues = new ArrayList<>();
        for (Colis c : colis) {
            vues.add(versVue(c));
        }
        return vues;
    }


    private static String statut(Colis colis) {
        if (colis.isLivre()) {
            return "Livré";
        }
        return colis.getTourneeId() == null ? "En attente" : "En cours de livraison";
    }

    private static Long lireId(String texte) {
        if (texte == null || texte.isBlank()) {
            return null;
        }
        try {
            return Long.valueOf(texte.strip());
        } catch (NumberFormatException e) {
            throw new RequeteInvalideException("Identifiant invalide");
        }
    }

    private static Ville lireVille(String texte, Map<String, String> erreurs) {
        if (texte == null || texte.isBlank()) {
            return null;
        }
        try {
            return Ville.valueOf(texte.strip());
        } catch (IllegalArgumentException e) {
            erreurs.put("ville", "Ville invalide");
            return null;
        }
    }

    private static LocalDate lireDate(String texte, Map<String, String> erreurs) {
        if (texte == null || texte.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(texte.strip());
        } catch (DateTimeParseException e) {
            erreurs.put("date", "Date invalide");
            return null;
        }
    }

    private static long lireLivreurId(String texte, Map<String, String> erreurs) {
        if (texte == null || texte.isBlank()) {
            return 0;
        }
        try {
            return Long.parseLong(texte.strip());
        } catch (NumberFormatException e) {
            erreurs.put("livreurId", "Livreur invalide");
            return 0;
        }
    }
}
