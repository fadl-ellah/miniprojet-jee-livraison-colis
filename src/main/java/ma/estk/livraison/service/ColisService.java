package ma.estk.livraison.service;

import java.util.List;
import java.util.Map;

import ma.estk.livraison.domain.Colis;
import ma.estk.livraison.domain.Ville;

public interface ColisService {

    List<Colis> rechercher(String texte, Boolean livre);

    Colis trouver(long id);

    long enregistrer(Colis colis);

    void supprimer(long id);

    void marquerLivre(long id);

    List<Colis> colisDeLaTournee(long tourneeId);

    List<Colis> colisDisponibles(Ville ville);

    Map<String, Long> statistiques();

    List<Colis> derniers(int limite);
}