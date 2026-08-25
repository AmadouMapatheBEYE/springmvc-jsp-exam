package com.groupeisi.webservices.dto;

import javax.xml.bind.annotation.*;
import java.util.List;

/**
 * Wrapper de réponse XML pour une liste de ressources
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ressourceListXmlResponse", propOrder = { "ressources" })
@XmlRootElement(name = "ressourceListXmlResponse")
public class RessourceListXmlResponse {

    @XmlElement(name = "ressources")
    private List<RessourceXml> ressources;

    public RessourceListXmlResponse() {
    }

    public RessourceListXmlResponse(List<RessourceXml> ressources) {
        this.ressources = ressources;
    }

    public List<RessourceXml> getRessources() {
        return ressources;
    }

    public void setRessources(List<RessourceXml> ressources) {
        this.ressources = ressources;
    }
}
