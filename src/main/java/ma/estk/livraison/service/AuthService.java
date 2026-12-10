package ma.estk.livraison.service;

import ma.estk.livraison.domain.UtilisateurSession;

public interface AuthService {

    UtilisateurSession authentifier(String login, String motDePasse);
}
