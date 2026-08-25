package com.groupeisi.metier.service.mapper;

import com.groupeisi.common.dto.Ressource;
import com.groupeisi.repository.entity.RessourceEntity;

/**
 * Mapper pour convertir entre DTO Ressource et Entity RessourceEntity
 */
public interface RessourceMapper {
    
    /**
     * Convertir un DTO Ressource en Entity RessourceEntity
     * @param ressource le DTO à convertir
     * @return l'entité correspondante
     */
    static RessourceEntity toRessourceEntity(Ressource ressource) {
        if (ressource == null) {
            return null;
        }
        
        RessourceEntity entity = new RessourceEntity();
        entity.setId(ressource.getId());
        entity.setNom(ressource.getNom());
        entity.setNature(ressource.getNature());
        entity.setEtat(ressource.isEtat());
        
        return entity;
    }
    
    /**
     * Convertir une Entity RessourceEntity en DTO Ressource
     * @param ressourceEntity l'entité à convertir
     * @return le DTO correspondant
     */
    static Ressource toRessourceDto(RessourceEntity ressourceEntity) {
        if (ressourceEntity == null) {
            return null;
        }
        
        Ressource dto = new Ressource();
        dto.setId(ressourceEntity.getId());
        dto.setNom(ressourceEntity.getNom());
        dto.setNature(ressourceEntity.getNature());
        dto.setEtat(ressourceEntity.isEtat());
        
        return dto;
    }
}
