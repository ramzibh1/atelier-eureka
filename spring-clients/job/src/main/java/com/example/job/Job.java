package com.example.job;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String entreprise;
    private String ville;

    public Job() {
    }

    public Job(String titre, String entreprise, String ville) {
        this.titre = titre;
        this.entreprise = entreprise;
        this.ville = ville;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getEntreprise() { return entreprise; }
    public void setEntreprise(String entreprise) { this.entreprise = entreprise; }
    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }
}
