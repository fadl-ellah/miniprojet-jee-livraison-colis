package ma.estk.livraison.domain;

public class RequeteInvalideException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public RequeteInvalideException(String message) {
        super(message);
    }
}