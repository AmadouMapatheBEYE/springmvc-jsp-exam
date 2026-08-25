package com.groupeisi.api.controller;

import com.groupeisi.common.dto.Ressource;
import com.groupeisi.metier.service.IRessourceService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

/**
 * Contrôleur REST JAX-RS pour la gestion des ressources
 */
@Path("/ressources")
public class RessourceController {

    private final IRessourceService ressourceService;

    public RessourceController() {
        ApplicationContext context = new AnnotationConfigApplicationContext(
                "com.groupeisi.metier", "com.groupeisi.repository");
        this.ressourceService = context.getBean(IRessourceService.class);
    }

    /**
     * Créer une nouvelle ressource
     * POST /rest/ressources
     */
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response create(Ressource ressource) {
        try {
            Ressource savedRessource = ressourceService.save(ressource);
            return Response.status(Response.Status.CREATED)
                    .entity(savedRessource)
                    .build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Erreur lors de la création: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    /**
     * Récupérer une ressource par son ID
     * GET /rest/ressources/{id}
     */
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getById(@PathParam("id") String id) {
        try {
            Ressource ressource = ressourceService.get(id);
            return Response.status(Response.Status.OK)
                    .entity(ressource)
                    .build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Erreur lors de la récupération: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    /**
     * Récupérer toutes les ressources
     * GET /rest/ressources
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAll() {
        try {
            List<Ressource> ressources = ressourceService.getAll();
            return Response.status(Response.Status.OK)
                    .entity(ressources)
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Erreur lors de la récupération: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    /**
     * Mettre à jour une ressource
     * PUT /rest/ressources/{id}
     */
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response update(@PathParam("id") String id, Ressource ressource) {
        try {
            ressource.setId(id);
            Ressource updatedRessource = ressourceService.update(ressource);
            return Response.status(Response.Status.OK)
                    .entity(updatedRessource)
                    .build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        } catch (RuntimeException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Erreur lors de la mise à jour: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    /**
     * Supprimer une ressource
     * DELETE /rest/ressources/{id}
     */
    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response delete(@PathParam("id") String id) {
        try {
            boolean deleted = ressourceService.delete(id);
            if (deleted) {
                return Response.status(Response.Status.OK)
                        .entity("{\"message\": \"Ressource supprimée avec succès\"}")
                        .build();
            } else {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("{\"error\": \"Ressource non trouvée\"}")
                        .build();
            }
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Erreur lors de la suppression: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    /**
     * Récupérer les ressources par nature
     * GET /rest/ressources/nature/{nature}
     */
    @GET
    @Path("/nature/{nature}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getByNature(@PathParam("nature") String nature) {
        try {
            List<Ressource> ressources = ressourceService.getByNature(nature);
            return Response.status(Response.Status.OK)
                    .entity(ressources)
                    .build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"" + e.getMessage() + "\"}")
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Erreur lors de la récupération: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    /**
     * Récupérer les ressources par état
     * GET /rest/ressources/etat/{etat}
     */
    @GET
    @Path("/etat/{etat}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getByEtat(@PathParam("etat") boolean etat) {
        try {
            List<Ressource> ressources = ressourceService.getByEtat(etat);
            return Response.status(Response.Status.OK)
                    .entity(ressources)
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Erreur lors de la récupération: " + e.getMessage() + "\"}")
                    .build();
        }
    }

    /**
     * Récupérer les ressources disponibles
     * GET /rest/ressources/disponibles
     */
    @GET
    @Path("/disponibles")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getDisponibles() {
        try {
            List<Ressource> ressources = ressourceService.getByEtat(true);
            return Response.status(Response.Status.OK)
                    .entity(ressources)
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Erreur lors de la récupération: " + e.getMessage() + "\"}")
                    .build();
        }
    }
}
