package com.groupeisi.metier.service;

import com.groupeisi.common.dto.Ressource;

import java.util.List;

/**
 * Interface Service pour la gestion des ressources
 */
public interface IRessourceService {
    
    /**
     * Sauvegarder une nouvelle ressource
     * @param ressource le DTO ressource à sauvegarder
     * @return le DTO ressource sauvegardée
     */
    Ressource save(Ressource ressource);
    
    /**
     * Récupérer une ressource par son identifiant
     * @param id l'identifiant de la ressource
     * @return le DTO ressource si trouvée
     * @throws RuntimeException si la ressource n'existe pas
     */
    Ressource get(String id);
    
    /**
     * Récupérer toutes les ressources
     * @return liste de tous les DTOs ressources
     */
    List<Ressource> getAll();
    
    /**
     * Supprimer une ressource par son identifiant
     * @param id l'identifiant de la ressource à supprimer
     * @return true si suppression réussie, false sinon
     */
    boolean delete(String id);
    
    /**
     * Mettre à jour une ressource existante
     * @param ressource le DTO ressource avec les nouvelles données
     * @return le DTO ressource mise à jour
     */
    Ressource update(Ressource ressource);
    
    /**
     * Récupérer les ressources par nature
     * @param nature la nature des ressources
     * @return liste des DTOs ressources de cette nature
     */
    List<Ressource> getByNature(String nature);
    
    /**
     * Récupérer les ressources par état
     * @param etat l'état des ressources (true = disponible, false = non disponible)
     * @return liste des DTOs ressources avec cet état
     */
    List<Ressource> getByEtat(boolean etat);
}
