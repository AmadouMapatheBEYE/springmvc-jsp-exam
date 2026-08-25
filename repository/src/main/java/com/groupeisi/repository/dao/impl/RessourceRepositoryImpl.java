package com.groupeisi.repository.dao.impl;

import com.groupeisi.repository.dao.IRessourceRepository;
import com.groupeisi.repository.entity.RessourceEntity;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

/**
 * Implémentation du repository Ressource avec JPA EntityManager
 */
@Repository
public class RessourceRepositoryImpl implements IRessourceRepository {
    
    private EntityManagerFactory entityManagerFactory;
    
    public RessourceRepositoryImpl() {
        this.entityManagerFactory = Persistence.createEntityManagerFactory("ressourcePU");
    }

    @Override
    public RessourceEntity save(RessourceEntity ressourceEntity) {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(ressourceEntity);
            em.getTransaction().commit();
            return ressourceEntity;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erreur lors de la sauvegarde de la ressource: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    @Override
    public Optional<RessourceEntity> findById(String id) {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            RessourceEntity ressource = em.find(RessourceEntity.class, id);
            return Optional.ofNullable(ressource);
        } finally {
            em.close();
        }
    }

    @Override
    public List<RessourceEntity> findAll() {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            TypedQuery<RessourceEntity> query = em.createQuery(
                "SELECT r FROM RessourceEntity r ORDER BY r.nom", RessourceEntity.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public boolean deleteById(String id) {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            em.getTransaction().begin();
            RessourceEntity ressource = em.find(RessourceEntity.class, id);
            if (ressource != null) {
                em.remove(ressource);
                em.getTransaction().commit();
                return true;
            }
            em.getTransaction().rollback();
            return false;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erreur lors de la suppression de la ressource: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    @Override
    public RessourceEntity update(RessourceEntity ressourceEntity) {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            em.getTransaction().begin();
            RessourceEntity updated = em.merge(ressourceEntity);
            em.getTransaction().commit();
            return updated;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Erreur lors de la mise à jour de la ressource: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    @Override
    public List<RessourceEntity> findByNature(String nature) {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            TypedQuery<RessourceEntity> query = em.createQuery(
                "SELECT r FROM RessourceEntity r WHERE r.nature = :nature ORDER BY r.nom", 
                RessourceEntity.class);
            query.setParameter("nature", nature);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<RessourceEntity> findByEtat(boolean etat) {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            TypedQuery<RessourceEntity> query = em.createQuery(
                "SELECT r FROM RessourceEntity r WHERE r.etat = :etat ORDER BY r.nom", 
                RessourceEntity.class);
            query.setParameter("etat", etat);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    /**
     * Méthode pour fermer l'EntityManagerFactory (appelée lors de l'arrêt de l'application)
     */
    public void close() {
        if (entityManagerFactory != null && entityManagerFactory.isOpen()) {
            entityManagerFactory.close();
        }
    }
}
