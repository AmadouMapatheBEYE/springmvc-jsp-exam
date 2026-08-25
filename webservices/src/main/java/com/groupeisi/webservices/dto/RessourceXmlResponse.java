package com.groupeisi.webservices.dto;

import javax.xml.bind.annotation.*;

/**
 * Wrapper de réponse XML pour le WebService SOAP
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ressourceXmlResponse", propOrder = { "ressource" })
@XmlRootElement(name = "ressourceXmlResponse")
public class RessourceXmlResponse {

    @XmlElement(name = "ressource", required = true)
    private RessourceXml ressource;

    public RessourceXmlResponse() {
    }

    public RessourceXmlResponse(RessourceXml ressource) {
        this.ressource = ressource;
    }

    public RessourceXml getRessource() {
        return ressource;
    }

    public void setRessource(RessourceXml ressource) {
        this.ressource = ressource;
    }
}
