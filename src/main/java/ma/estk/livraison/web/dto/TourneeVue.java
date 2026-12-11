package ma.estk.livraison.web.dto;

public class TourneeVue {

    private Long id;
    private String date;
    private String ville;
    private String livreurNom;
    private long nombreColis;
    private String capacite;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getLivreurNom() { return livreurNom; }
    public void setLivreurNom(String livreurNom) { this.livreurNom = livreurNom; }

    public long getNombreColis() { return nombreColis; }
    public void setNombreColis(long nombreColis) { this.nombreColis = nombreColis; }

    public String getCapacite() { return capacite; }
    public void setCapacite(String capacite) { this.capacite = capacite; }
}