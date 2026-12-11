package ma.estk.livraison.web.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.Map;

import ma.estk.livraison.domain.Colis;
import ma.estk.livraison.domain.Livreur;
import ma.estk.livraison.domain.RequeteInvalideException;
import ma.estk.livraison.domain.Tournee;
import ma.estk.livraison.domain.ValidationException;
import ma.estk.livraison.domain.Ville;

public final class Mappers {

    private static final DateTimeFormatter JOUR =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter JOUR_HEURE =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private Mappers() {
    }

   

    public static Livreur versLivreur(LivreurForm form) {
        Long id = null;
        if (form.getId() != null && !form.getId().isBlank()) {
            try {
                id = Long.valueOf(form.getId().strip());
            } catch (NumberFormatException e) {
                throw new RequeteInvalideException("Identifiant invalide");
            }
        }
        return new Livreur(id, form.getNom(), form.getTelephone());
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

        Long id = lireId(form.getId());

        LocalDate date = null;
        if (form.getDate() != null && !form.getDate().isBlank()) {
            try {
                date = LocalDate.parse(form.getDate().strip());
            } catch (DateTimeParseException e) {
                erreurs.put("date", "Date invalide");
            }
        }

        Ville ville = lireVille(form.getVille(), erreurs);

        long livreurId = 0;
        if (form.getLivreurId() == null || form.getLivreurId().isBlank()) {
            erreurs.put("livreurId", "Obligatoire");
        } else {
            try {
                livreurId = Long.parseLong(form.getLivreurId().strip());
            } catch (NumberFormatException e) {
                erreurs.put("livreurId", "Livreur invalide");
            }
        }

        if (!erreurs.isEmpty()) {
            throw new ValidationException(erreurs);
        }

        Tournee tournee = new Tournee();
        tournee.setId(id);
        tournee.setDate(date);
        tournee.setVille(ville);
        tournee.setLivreurId(livreurId);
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
        vue.setDate(tournee.getDate() == null ? "" : tournee.getDate().format(JOUR));
        vue.setVille(tournee.getVille() == null ? "" : tournee.getVille().getLibelle());
        vue.setLivreurNom(tournee.getLivreurNom());
        vue.setNombreColis(tournee.getNombreColis());
        vue.setCapacite(tournee.getNombreColis() + " / " + Tournee.CAPACITE_MAX);
        return vue;
    }


    public static Colis versColis(ColisForm form) {
        Map<String, String> erreurs = new LinkedHashMap<>();

        Long id = lireId(form.getId());

        Ville ville = lireVille(form.getVille(), erreurs);
        if (ville == null && !erreurs.containsKey("ville")) {
            erreurs.put("ville", "Obligatoire");
        }

        if (!erreurs.isEmpty()) {
            throw new ValidationException(erreurs);
        }

        Colis colis = new Colis();
        colis.setId(id);
        colis.setNumeroSuivi(form.getNumeroSuivi());
        colis.setExpediteur(form.getExpediteur());
        colis.setDestinataire(form.getDestinataire());
        colis.setAdresse(form.getAdresse());
        colis.setVille(ville);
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

        if (colis.isLivre()) {
            vue.setStatut("Livré");
        } else if (colis.getTourneeId() != null) {
            vue.setStatut("En cours de livraison");
        } else {
            vue.setStatut("En attente");
        }

        vue.setTournee(colis.getTourneeId() == null
                ? "—" : String.valueOf(colis.getTourneeId()));
        LocalDateTime creation = colis.getDateCreation();
        vue.setDateCreation(creation == null ? "" : creation.format(JOUR_HEURE));
        vue.setModifiable(!colis.isLivre());
        vue.setLivrable(!colis.isLivre() && colis.getTourneeId() != null);
        return vue;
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
}
