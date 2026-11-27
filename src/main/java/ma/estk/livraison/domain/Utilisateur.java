package ma.estk.livraison.domain;

import java.io.Serializable;

public class Utilisateur implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String nomUtilisateur;
    private Role role;

    public Utilisateur() { }

    public Utilisateur(Long id, String nomUtilisateur, Role role) {
        this.id = id;
        this.nomUtilisateur = nomUtilisateur;
        this.role = role;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomUtilisateur() { return nomUtilisateur; }
    public void setNomUtilisateur(String nomUtilisateur) { this.nomUtilisateur = nomUtilisateur; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}