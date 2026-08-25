package com.groupeisi.webservices.mapper;

import com.groupeisi.common.dto.Ressource;
import com.groupeisi.webservices.dto.RessourceXml;

/**
 * Mapper pour convertir entre DTO Ressource et RessourceXml
 */
public interface RessourceMapper {
    
    /**
     * Convertir un DTO Ressource en RessourceXml
     * @param ressource le DTO à convertir
     * @return l'objet XML correspondant
     */
    static RessourceXml toRessourceXml(Ressource ressource) {
        if (ressource == null) {
            return null;
        }
        
        RessourceXml ressourceXml = new RessourceXml();
        ressourceXml.setId(ressource.getId());
        ressourceXml.setNom(ressource.getNom());
        ressourceXml.setNature(ressource.getNature());
        ressourceXml.setEtat(ressource.isEtat());
        
        return ressourceXml;
    }
    
    /**
     * Convertir un RessourceXml en DTO Ressource
     * @param ressourceXml l'objet XML à convertir
     * @return le DTO correspondant
     */
    static Ressource toRessource(RessourceXml ressourceXml) {
        if (ressourceXml == null) {
            return null;
        }
        
        Ressource ressource = new Ressource();
        ressource.setId(ressourceXml.getId());
        ressource.setNom(ressourceXml.getNom());
        ressource.setNature(ressourceXml.getNature());
        ressource.setEtat(ressourceXml.isEtat());
        
        return ressource;
    }
}
