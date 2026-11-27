package ma.estk.livraison.domain;

public enum Ville {
    SAFI("Safi"),
    MARRAKECH("Marrakech"),
    CASABLANCA("Casablanca"),
    AGADIR("Agadir"),
    RABAT("Rabat"),
    FES("Fès"),
    TANGER("Tanger");

    private final String libelle;

    Ville(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}