package com.groupeisi.repository.dao;

import com.groupeisi.repository.entity.RessourceEntity;

import java.util.List;
import java.util.Optional;

/**
 * Interface Repository pour les opérations CRUD sur Ressource
 */
public interface IRessourceRepository {
    
    /**
     * Sauvegarder une ressource
     * @param ressourceEntity l'entité ressource à sauvegarder
     * @return l'entité sauvegardée
     */
    RessourceEntity save(RessourceEntity ressourceEntity);
    
    /**
     * Récupérer une ressource par son identifiant
     * @param id l'identifiant de la ressource
     * @return Optional contenant l'entité si trouvée
     */
    Optional<RessourceEntity> findById(String id);
    
    /**
     * Récupérer toutes les ressources
     * @return liste de toutes les ressources
     */
    List<RessourceEntity> findAll();
    
    /**
     * Supprimer une ressource par son identifiant
     * @param id l'identifiant de la ressource à supprimer
     * @return true si suppression réussie, false sinon
     */
    boolean deleteById(String id);
    
    /**
     * Mettre à jour une ressource
     * @param ressourceEntity l'entité ressource à mettre à jour
     * @return l'entité mise à jour
     */
    RessourceEntity update(RessourceEntity ressourceEntity);
    
    /**
     * Récupérer les ressources par nature
     * @param nature la nature des ressources
     * @return liste des ressources de cette nature
     */
    List<RessourceEntity> findByNature(String nature);
    
    /**
     * Récupérer les ressources par état
     * @param etat l'état des ressources (true = disponible, false = non disponible)
     * @return liste des ressources avec cet état
     */
    List<RessourceEntity> findByEtat(boolean etat);
}
