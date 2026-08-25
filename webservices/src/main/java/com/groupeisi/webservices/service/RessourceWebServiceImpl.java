package com.groupeisi.webservices.service;

import com.groupeisi.common.dto.Ressource;
import com.groupeisi.metier.service.IRessourceService;
import com.groupeisi.webservices.dto.RessourceListXmlResponse;
import com.groupeisi.webservices.dto.RessourceXml;
import com.groupeisi.webservices.dto.RessourceXmlResponse;
import com.groupeisi.webservices.mapper.RessourceMapper;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.jws.WebService;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implémentation du WebService SOAP pour la gestion des ressources
 */
@WebService(endpointInterface = "com.groupeisi.webservices.service.RessourceWebService", 
            name = "RessourceWebService")
public class RessourceWebServiceImpl implements RessourceWebService {

    private final IRessourceService ressourceService;

    public RessourceWebServiceImpl() {
        ApplicationContext context = new AnnotationConfigApplicationContext(
                "com.groupeisi.metier", "com.groupeisi.repository");
        this.ressourceService = context.getBean(IRessourceService.class);
    }

    @Override
    public RessourceXmlResponse get(String id) {
        try {
            Ressource ressource = ressourceService.get(id);
            RessourceXml ressourceXml = RessourceMapper.toRessourceXml(ressource);
            return new RessourceXmlResponse(ressourceXml);
        } catch (RuntimeException e) {
            throw new RuntimeException("Erreur lors de la récupération de la ressource: " + e.getMessage());
        }
    }

    @Override
    public RessourceXmlResponse save(RessourceXml ressourceXml) {
        try {
            Ressource ressource = RessourceMapper.toRessource(ressourceXml);
            Ressource savedRessource = ressourceService.save(ressource);
            RessourceXml savedRessourceXml = RessourceMapper.toRessourceXml(savedRessource);
            return new RessourceXmlResponse(savedRessourceXml);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Données invalides: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la sauvegarde: " + e.getMessage());
        }
    }

    @Override
    public RessourceListXmlResponse getAll() {
        try {
            List<Ressource> ressources = ressourceService.getAll();
            List<RessourceXml> ressourcesXml = ressources.stream()
                    .map(RessourceMapper::toRessourceXml)
                    .collect(Collectors.toList());
            return new RessourceListXmlResponse(ressourcesXml);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la récupération des ressources: " + e.getMessage());
        }
    }

    @Override
    public RessourceXmlResponse update(RessourceXml ressourceXml) {
        try {
            Ressource ressource = RessourceMapper.toRessource(ressourceXml);
            Ressource updatedRessource = ressourceService.update(ressource);
            RessourceXml updatedRessourceXml = RessourceMapper.toRessourceXml(updatedRessource);
            return new RessourceXmlResponse(updatedRessourceXml);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Données invalides: " + e.getMessage());
        } catch (RuntimeException e) {
            throw new RuntimeException("Ressource non trouvée: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la mise à jour: " + e.getMessage());
        }
    }

    @Override
    public boolean delete(String id) {
        try {
            return ressourceService.delete(id);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la suppression: " + e.getMessage());
        }
    }

    @Override
    public RessourceListXmlResponse getByNature(String nature) {
        try {
            List<Ressource> ressources = ressourceService.getByNature(nature);
            List<RessourceXml> ressourcesXml = ressources.stream()
                    .map(RessourceMapper::toRessourceXml)
                    .collect(Collectors.toList());
            return new RessourceListXmlResponse(ressourcesXml);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Nature invalide: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la récupération par nature: " + e.getMessage());
        }
    }

    @Override
    public RessourceListXmlResponse getByEtat(boolean etat) {
        try {
            List<Ressource> ressources = ressourceService.getByEtat(etat);
            List<RessourceXml> ressourcesXml = ressources.stream()
                    .map(RessourceMapper::toRessourceXml)
                    .collect(Collectors.toList());
            return new RessourceListXmlResponse(ressourcesXml);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la récupération par état: " + e.getMessage());
        }
    }
}
