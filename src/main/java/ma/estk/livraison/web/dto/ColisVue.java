package ma.estk.livraison.web.dto;

public class ColisVue {

    private Long id;
    private String numeroSuivi;
    private String expediteur;
    private String destinataire;
    private String adresse;
    private String ville;
    private String statut;
    private String tournee;
    private String dateCreation;
    private boolean modifiable;
    private boolean livrable;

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

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getTournee() { return tournee; }
    public void setTournee(String tournee) { this.tournee = tournee; }

    public String getDateCreation() { return dateCreation; }
    public void setDateCreation(String dateCreation) { this.dateCreation = dateCreation; }

    public boolean isModifiable() { return modifiable; }
    public void setModifiable(boolean modifiable) { this.modifiable = modifiable; }

    public boolean isLivrable() { return livrable; }
    public void setLivrable(boolean livrable) { this.livrable = livrable; }
}