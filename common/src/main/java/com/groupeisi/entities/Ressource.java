package com.groupeisi.entities;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Entity
@Table(name = "ressources")
public class Ressource {
    
    @Id
    private String id;
    
    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, max = 100, message = "Le nom doit contenir entre 2 et 100 caractères")
    private String nom;
    
    @NotBlank(message = "La nature est obligatoire")
    @Size(min = 2, max = 50, message = "La nature doit contenir entre 2 et 50 caractères")
    private String nature;
    
    @Column(name = "etat")
    private Boolean etat = true;
    
    // Constructeurs
    public Ressource() {}
    
    public Ressource(String id, String nom, String nature, Boolean etat) {
        this.id = id;
        this.nom = nom;
        this.nature = nature;
        this.etat = etat;
    }
    
    // Getters et Setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getNature() {
        return nature;
    }
    
    public void setNature(String nature) {
        this.nature = nature;
    }
    
    public Boolean getEtat() {
        return etat;
    }
    
    public void setEtat(Boolean etat) {
        this.etat = etat;
    }
    
    @Override
    public String toString() {
        return "Ressource{" +
                "id='" + id + '\'' +
                ", nom='" + nom + '\'' +
                ", nature='" + nature + '\'' +
                ", etat=" + etat +
                '}';
    }
}