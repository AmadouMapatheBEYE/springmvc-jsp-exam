package com.groupeisi.repository.entity;

import javax.persistence.*;

/**
 * Entité JPA pour Ressource
 */
@Entity
@Table(name = "ressources")
public class RessourceEntity {
    
    @Id
    @Column(name = "id", nullable = false, length = 50)
    private String id;
    
    @Column(name = "nom", nullable = false, length = 100)
    private String nom;
    
    @Column(name = "nature", nullable = false, length = 50)
    private String nature;
    
    @Column(name = "etat", nullable = false)
    private boolean etat;

    public RessourceEntity() {
    }

    public RessourceEntity(String id, String nom, String nature, boolean etat) {
        this.id = id;
        this.nom = nom;
        this.nature = nature;
        this.etat = etat;
    }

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

    public boolean isEtat() {
        return etat;
    }

    public void setEtat(boolean etat) {
        this.etat = etat;
    }

    @Override
    public String toString() {
        return "RessourceEntity{" +
                "id='" + id + '\'' +
                ", nom='" + nom + '\'' +
                ", nature='" + nature + '\'' +
                ", etat=" + etat +
                '}';
    }
}
