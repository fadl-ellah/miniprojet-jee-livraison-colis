package ma.estk.livraison.web.dto;

public class TourneeForm {

    private String id;
    private String date;
    private String ville;
    private String livreurId;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getLivreurId() { return livreurId; }
    public void setLivreurId(String livreurId) { this.livreurId = livreurId; }
}