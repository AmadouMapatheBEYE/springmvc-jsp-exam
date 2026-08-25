package com.groupeisi.common.dto;

import java.io.Serializable;

/**
 * DTO pour l'entité Ressource
 */
public class Ressource implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** Identifiant de la ressource */
    private String id;
    
    /** Nom de la ressource */
    private String nom;
    
    /** Nature de la ressource */
    private String nature;
    
    /** État de la ressource (disponible/non disponible) */
    private boolean etat;

    public Ressource() {
    }

    public Ressource(String id, String nom, String nature, boolean etat) {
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
        return "Ressource{" +
                "id='" + id + '\'' +
                ", nom='" + nom + '\'' +
                ", nature='" + nature + '\'' +
                ", etat=" + etat +
                '}';
    }
}
