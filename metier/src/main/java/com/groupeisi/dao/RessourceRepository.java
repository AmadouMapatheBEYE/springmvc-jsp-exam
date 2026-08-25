package com.groupeisi.dao;

import com.groupeisi.entities.Ressource;
import org.springframework.stereotype.Repository;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

@Repository
public class RessourceRepository {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    public List<Ressource> findAll() {
        TypedQuery<Ressource> query = entityManager.createQuery(
            "SELECT r FROM Ressource r ORDER BY r.nom", Ressource.class);
        return query.getResultList();
    }
    
    public Optional<Ressource> findById(String id) {
        Ressource ressource = entityManager.find(Ressource.class, id);
        return Optional.ofNullable(ressource);
    }
    
    public Ressource save(Ressource ressource) {
        if (entityManager.contains(ressource)) {
            return entityManager.merge(ressource);
        } else {
            entityManager.persist(ressource);
            return ressource;
        }
    }
    
    public void deleteById(String id) {
        Ressource ressource = entityManager.find(Ressource.class, id);
        if (ressource != null) {
            entityManager.remove(ressource);
        }
    }
    
    public boolean existsById(String id) {
        return findById(id).isPresent();
    }
    
    public List<Ressource> findByEtat(Boolean etat) {
        TypedQuery<Ressource> query = entityManager.createQuery(
            "SELECT r FROM Ressource r WHERE r.etat = :etat ORDER BY r.nom", Ressource.class);
        query.setParameter("etat", etat);
        return query.getResultList();
    }
}