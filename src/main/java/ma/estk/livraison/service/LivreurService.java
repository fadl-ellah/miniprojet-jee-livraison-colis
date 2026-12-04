package ma.estk.livraison.service;

import java.util.List;

import ma.estk.livraison.domain.Livreur;

public interface LivreurService {

    List<Livreur> tous();

    Livreur trouver(long id);

    long enregistrer(Livreur livreur);

    void supprimer(long id);
}