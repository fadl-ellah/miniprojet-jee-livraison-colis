package ma.estk.livraison.web.dto;

import ma.estk.livraison.domain.Livreur;
import ma.estk.livraison.domain.RequeteInvalideException;

public final class Mappers {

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
}
