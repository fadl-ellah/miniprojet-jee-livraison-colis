package ma.estk.livraison.domain;

import java.io.Serializable;
import java.time.LocalDate;

public class Tournee implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final int CAPACITE_MAX = 10;

    private Long id;
    private LocalDate date;
    private Ville ville;
    private long livreurId;
    private String livreurNom;
    private long nombreColis;

    public Tournee() { }

    public Tournee(Long id, LocalDate date, Ville ville, long livreurId,
                   String livreurNom, long nombreColis) {
        this.id = id;
        this.date = date;
        this.ville = ville;
        this.livreurId = livreurId;
        this.livreurNom = livreurNom;
        this.nombreColis = nombreColis;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Ville getVille() { return ville; }
    public void setVille(Ville ville) { this.ville = ville; }

    public long getLivreurId() { return livreurId; }
    public void setLivreurId(long livreurId) { this.livreurId = livreurId; }

    public String getLivreurNom() { return livreurNom; }
    public void setLivreurNom(String livreurNom) { this.livreurNom = livreurNom; }

    public long getNombreColis() { return nombreColis; }
    public void setNombreColis(long nombreColis) { this.nombreColis = nombreColis; }
}