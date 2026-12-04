package ma.estk.livraison.service;

import java.util.List;

import ma.estk.livraison.domain.Tournee;

public interface TourneeService {

    List<Tournee> tous();

    Tournee trouver(long id);

    long enregistrer(Tournee tournee);

    void supprimer(long id);

    void affecter(long tourneeId, long colisId);

    long compterAujourdhui();
}