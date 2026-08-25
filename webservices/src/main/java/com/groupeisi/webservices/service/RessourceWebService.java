package com.groupeisi.webservices.service;

import com.groupeisi.webservices.dto.RessourceListXmlResponse;
import com.groupeisi.webservices.dto.RessourceXml;
import com.groupeisi.webservices.dto.RessourceXmlResponse;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.xml.ws.RequestWrapper;

/**
 * Interface du WebService SOAP pour la gestion des ressources
 */
@WebService
public interface RessourceWebService {

    /**
     * Récupérer une ressource par son ID
     * @param id l'identifiant de la ressource
     * @return la ressource trouvée
     */
    @WebMethod(operationName = "getRessource")
    @WebResult(name = "ressourceResponse")
    @RequestWrapper(localName = "ressourceRequestGet")
    RessourceXmlResponse get(@WebParam(name = "id") String id);

    /**
     * Sauvegarder une nouvelle ressource
     * @param ressource la ressource à sauvegarder
     * @return la ressource sauvegardée
     */
    @WebMethod(operationName = "saveRessource")
    @WebResult(name = "ressourceResponse")
    @RequestWrapper(localName = "ressourceRequestSave")
    RessourceXmlResponse save(@WebParam(name = "ressource") RessourceXml ressource);

    /**
     * Récupérer toutes les ressources
     * @return liste de toutes les ressources
     */
    @WebMethod(operationName = "getAllRessources")
    @WebResult(name = "ressourceListResponse")
    @RequestWrapper(localName = "ressourceRequestGetAll")
    RessourceListXmlResponse getAll();

    /**
     * Mettre à jour une ressource
     * @param ressource la ressource à mettre à jour
     * @return la ressource mise à jour
     */
    @WebMethod(operationName = "updateRessource")
    @WebResult(name = "ressourceResponse")
    @RequestWrapper(localName = "ressourceRequestUpdate")
    RessourceXmlResponse update(@WebParam(name = "ressource") RessourceXml ressource);

    /**
     * Supprimer une ressource
     * @param id l'identifiant de la ressource à supprimer
     * @return true si suppression réussie
     */
    @WebMethod(operationName = "deleteRessource")
    @WebResult(name = "deleteResult")
    @RequestWrapper(localName = "ressourceRequestDelete")
    boolean delete(@WebParam(name = "id") String id);

    /**
     * Récupérer les ressources par nature
     * @param nature la nature des ressources
     * @return liste des ressources de cette nature
     */
    @WebMethod(operationName = "getRessourcesByNature")
    @WebResult(name = "ressourceListResponse")
    @RequestWrapper(localName = "ressourceRequestGetByNature")
    RessourceListXmlResponse getByNature(@WebParam(name = "nature") String nature);

    /**
     * Récupérer les ressources par état
     * @param etat l'état des ressources
     * @return liste des ressources avec cet état
     */
    @WebMethod(operationName = "getRessourcesByEtat")
    @WebResult(name = "ressourceListResponse")
    @RequestWrapper(localName = "ressourceRequestGetByEtat")
    RessourceListXmlResponse getByEtat(@WebParam(name = "etat") boolean etat);
}
