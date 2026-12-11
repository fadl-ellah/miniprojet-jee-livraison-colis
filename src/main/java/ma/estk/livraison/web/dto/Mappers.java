package ma.estk.livraison.web.dto;

import ma.estk.livraison.domain.Livreur;
import ma.estk.livraison.domain.RequeteInvalideException;

public final class Mappers {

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
}