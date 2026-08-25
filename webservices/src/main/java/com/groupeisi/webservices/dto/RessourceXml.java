package com.groupeisi.webservices.dto;

import javax.xml.bind.annotation.*;
import java.io.Serializable;

/**
 * DTO XML pour le WebService SOAP Ressource
 */
@XmlRootElement(name = "ressource")
@XmlAccessorType(XmlAccessType.FIELD)
public class RessourceXml implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** Identifiant de la ressource */
    @XmlElement(name = "id", required = true)
    private String id;
    
    /** Nom de la ressource */
    @XmlElement(name = "nom", required = true)
    private String nom;
    
    /** Nature de la ressource */
    @XmlElement(name = "nature", required = true)
    private String nature;
    
    /** État de la ressource */
    @XmlElement(name = "etat", required = true)
    private boolean etat;

    public RessourceXml() {
    }

    public RessourceXml(String id, String nom, String nature, boolean etat) {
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
        return "RessourceXml{" +
                "id='" + id + '\'' +
                ", nom='" + nom + '\'' +
                ", nature='" + nature + '\'' +
                ", etat=" + etat +
                '}';
    }
}
