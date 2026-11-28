package ma.estk.livraison.domain;

import java.io.Serializable;

public class Livreur implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String nom;
    private String telephone;

    public Livreur() {
    }

    public Livreur(Long id, String nom, String telephone) {
        this.id = id;
        this.nom = nom;
        this.telephone = telephone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
}