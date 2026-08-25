package com.groupeisi.metier.service.impl;

import com.groupeisi.common.dto.Ressource;
import com.groupeisi.metier.service.IRessourceService;
import com.groupeisi.metier.service.mapper.RessourceMapper;
import com.groupeisi.repository.dao.IRessourceRepository;
import com.groupeisi.repository.entity.RessourceEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implémentation du service de gestion des ressources
 */
@Service
public class RessourceServiceImpl implements IRessourceService {

    @Autowired
    private IRessourceRepository ressourceRepository;

    @Override
    public Ressource save(Ressource ressource) {
        if (ressource == null) {
            throw new IllegalArgumentException("La ressource ne peut pas être null");
        }
        
        if (ressource.getId() == null || ressource.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("L'identifiant de la ressource est obligatoire");
        }
        
        if (ressource.getNom() == null || ressource.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de la ressource est obligatoire");
        }
        
        if (ressource.getNature() == null || ressource.getNature().trim().isEmpty()) {
            throw new IllegalArgumentException("La nature de la ressource est obligatoire");
        }
        
        RessourceEntity entity = RessourceMapper.toRessourceEntity(ressource);
        RessourceEntity savedEntity = ressourceRepository.save(entity);
        return RessourceMapper.toRessourceDto(savedEntity);
    }

    @Override
    public Ressource get(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("L'identifiant ne peut pas être null ou vide");
        }
        
        Optional<RessourceEntity> entityOptional = ressourceRepository.findById(id);
        
        if (!entityOptional.isPresent()) {
            throw new RuntimeException("Aucune ressource trouvée pour l'identifiant: " + id);
        }
        
        return RessourceMapper.toRessourceDto(entityOptional.get());
    }

    @Override
    public List<Ressource> getAll() {
        List<RessourceEntity> entities = ressourceRepository.findAll();
        return entities.stream()
                .map(RessourceMapper::toRessourceDto)
                .collect(Collectors.toList());
    }

    @Override
    public boolean delete(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("L'identifiant ne peut pas être null ou vide");
        }
        
        return ressourceRepository.deleteById(id);
    }

    @Override
    public Ressource update(Ressource ressource) {
        if (ressource == null) {
            throw new IllegalArgumentException("La ressource ne peut pas être null");
        }
        
        if (ressource.getId() == null || ressource.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("L'identifiant de la ressource est obligatoire pour la mise à jour");
        }
        
        // Vérifier que la ressource existe
        Optional<RessourceEntity> existingEntity = ressourceRepository.findById(ressource.getId());
        if (!existingEntity.isPresent()) {
            throw new RuntimeException("La ressource avec l'identifiant " + ressource.getId() + " n'existe pas");
        }
        
        RessourceEntity entity = RessourceMapper.toRessourceEntity(ressource);
        RessourceEntity updatedEntity = ressourceRepository.update(entity);
        return RessourceMapper.toRessourceDto(updatedEntity);
    }

    @Override
    public List<Ressource> getByNature(String nature) {
        if (nature == null || nature.trim().isEmpty()) {
            throw new IllegalArgumentException("La nature ne peut pas être null ou vide");
        }
        
        List<RessourceEntity> entities = ressourceRepository.findByNature(nature);
        return entities.stream()
                .map(RessourceMapper::toRessourceDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<Ressource> getByEtat(boolean etat) {
        List<RessourceEntity> entities = ressourceRepository.findByEtat(etat);
        return entities.stream()
                .map(RessourceMapper::toRessourceDto)
                .collect(Collectors.toList());
    }
}
