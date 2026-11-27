package ma.estk.livraison.domain;

import java.util.Map;

public class ValidationException extends MetierException {
    private final Map<String, String> erreurs;

    public ValidationException(Map<String, String> erreurs) {
        this(erreurs, null);
    }

    public ValidationException(Map<String, String> erreurs, Throwable cause) {
        super("Données invalides : " + erreurs, cause);
        this.erreurs = Map.copyOf(erreurs);
    }

    public Map<String, String> erreurs() {
        return erreurs;
    }
}