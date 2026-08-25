package com.groupeisi.service;

import com.groupeisi.dao.RessourceRepository;
import com.groupeisi.entities.Ressource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class RessourceService {
    
    @Autowired
    private RessourceRepository ressourceRepository;
    
    @Transactional(readOnly = true)
    public List<Ressource> getAllRessources() {
        return ressourceRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Optional<Ressource> getRessourceById(String id) {
        return ressourceRepository.findById(id);
    }
    
    public Ressource createRessource(Ressource ressource) {
        // Générer un ID unique si pas fourni
        if (ressource.getId() == null || ressource.getId().isEmpty()) {
            ressource.setId(UUID.randomUUID().toString());
        }
        
        // Vérifier si l'ID existe déjà
        if (ressourceRepository.existsById(ressource.getId())) {
            throw new IllegalArgumentException("Une ressource avec cet ID existe déjà");
        }
        
        return ressourceRepository.save(ressource);
    }
    
    public Ressource updateRessource(String id, Ressource ressource) {
        Optional<Ressource> existingRessource = ressourceRepository.findById(id);
        if (!existingRessource.isPresent()) {
            throw new IllegalArgumentException("Ressource non trouvée avec l'ID: " + id);
        }
        
        ressource.setId(id);
        return ressourceRepository.save(ressource);
    }
    
    public void deleteRessource(String id) {
        if (!ressourceRepository.existsById(id)) {
            throw new IllegalArgumentException("Ressource non trouvée avec l'ID: " + id);
        }
        ressourceRepository.deleteById(id);
    }
    
    @Transactional(readOnly = true)
    public List<Ressource> getRessourcesByEtat(Boolean etat) {
        return ressourceRepository.findByEtat(etat);
    }
    
    public void toggleEtat(String id) {
        Optional<Ressource> ressourceOpt = ressourceRepository.findById(id);
        if (ressourceOpt.isPresent()) {
            Ressource ressource = ressourceOpt.get();
            ressource.setEtat(!ressource.getEtat());
            ressourceRepository.save(ressource);
        }
    }
}