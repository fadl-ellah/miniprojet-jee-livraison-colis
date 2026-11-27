package ma.estk.livraison.domain;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Colis implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String numeroSuivi;
    private String expediteur;
    private String destinataire;
    private String adresse;
    private Ville ville;
    private boolean livre;
    private Long tourneeId;
    private LocalDateTime dateCreation;

    public Colis() { }

    public Colis(Long id, String numeroSuivi, String expediteur, String destinataire,
                 String adresse, Ville ville, boolean livre, Long tourneeId,
                 LocalDateTime dateCreation) {
        this.id = id;
        this.numeroSuivi = numeroSuivi;
        this.expediteur = expediteur;
        this.destinataire = destinataire;
        this.adresse = adresse;
        this.ville = ville;
        this.livre = livre;
        this.tourneeId = tourneeId;
        this.dateCreation = dateCreation;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNumeroSuivi() { return numeroSuivi; }
    public void setNumeroSuivi(String numeroSuivi) { this.numeroSuivi = numeroSuivi; }

    public String getExpediteur() { return expediteur; }
    public void setExpediteur(String expediteur) { this.expediteur = expediteur; }

    public String getDestinataire() { return destinataire; }
    public void setDestinataire(String destinataire) { this.destinataire = destinataire; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public Ville getVille() { return ville; }
    public void setVille(Ville ville) { this.ville = ville; }

    public boolean isLivre() { return livre; }
    public void setLivre(boolean livre) { this.livre = livre; }

    public Long getTourneeId() { return tourneeId; }
    public void setTourneeId(Long tourneeId) { this.tourneeId = tourneeId; }

    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
}