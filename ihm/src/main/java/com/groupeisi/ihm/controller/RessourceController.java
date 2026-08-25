package com.groupeisi.ihm.controller;

import com.groupeisi.common.dto.Ressource;
import com.groupeisi.metier.service.IRessourceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Contrôleur Spring MVC pour la gestion des ressources
 */
@Controller
@RequestMapping("/ressources")
public class RessourceController {
    
    private static final Logger log = LoggerFactory.getLogger(RessourceController.class);
    
    @Autowired
    private IRessourceService ressourceService;
    
    /**
     * Afficher la liste de toutes les ressources
     */
    @GetMapping
    public String listRessources(Model model) {
        log.info("Affichage de la liste des ressources");
        try {
            List<Ressource> ressources = ressourceService.getAll();
            model.addAttribute("ressources", ressources);
            model.addAttribute("pageTitle", "Liste des Ressources");
            return "ressource/list";
        } catch (Exception e) {
            log.error("Erreur lors de la récupération des ressources", e);
            model.addAttribute("errorMessage", "Erreur lors de la récupération des ressources: " + e.getMessage());
            return "ressource/list";
        }
    }
    
    /**
     * Afficher le formulaire de création d'une nouvelle ressource
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        log.info("Affichage du formulaire de création");
        model.addAttribute("ressource", new Ressource());
        model.addAttribute("pageTitle", "Nouvelle Ressource");
        model.addAttribute("isEdit", false);
        return "ressource/form";
    }
    
    /**
     * Sauvegarder une nouvelle ressource
     */
    @PostMapping("/save")
    public String saveRessource(@ModelAttribute("ressource") Ressource ressource,
                                RedirectAttributes redirectAttributes) {
        log.info("Sauvegarde d'une nouvelle ressource: {}", ressource);
        try {
            ressourceService.save(ressource);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Ressource créée avec succès: " + ressource.getNom());
            return "redirect:/ressources";
        } catch (Exception e) {
            log.error("Erreur lors de la sauvegarde de la ressource", e);
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Erreur lors de la création: " + e.getMessage());
            return "redirect:/ressources/new";
        }
    }
    
    /**
     * Afficher le formulaire d'édition d'une ressource
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") String id, Model model,
                               RedirectAttributes redirectAttributes) {
        log.info("Affichage du formulaire d'édition pour la ressource: {}", id);
        try {
            Ressource ressource = ressourceService.get(id);
            model.addAttribute("ressource", ressource);
            model.addAttribute("pageTitle", "Modifier Ressource");
            model.addAttribute("isEdit", true);
            return "ressource/form";
        } catch (Exception e) {
            log.error("Erreur lors de la récupération de la ressource", e);
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Ressource non trouvée: " + e.getMessage());
            return "redirect:/ressources";
        }
    }
    
    /**
     * Mettre à jour une ressource
     */
    @PostMapping("/update")
    public String updateRessource(@ModelAttribute("ressource") Ressource ressource,
                                  RedirectAttributes redirectAttributes) {
        log.info("Mise à jour de la ressource: {}", ressource.getId());
        try {
            ressourceService.update(ressource);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Ressource mise à jour avec succès: " + ressource.getNom());
            return "redirect:/ressources";
        } catch (Exception e) {
            log.error("Erreur lors de la mise à jour de la ressource", e);
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Erreur lors de la mise à jour: " + e.getMessage());
            return "redirect:/ressources/edit/" + ressource.getId();
        }
    }
    
    /**
     * Supprimer une ressource
     */
    @GetMapping("/delete/{id}")
    public String deleteRessource(@PathVariable("id") String id,
                                  RedirectAttributes redirectAttributes) {
        log.info("Suppression de la ressource: {}", id);
        try {
            boolean deleted = ressourceService.delete(id);
            if (deleted) {
                redirectAttributes.addFlashAttribute("successMessage", 
                    "Ressource supprimée avec succès");
            } else {
                redirectAttributes.addFlashAttribute("errorMessage", 
                    "Ressource non trouvée");
            }
        } catch (Exception e) {
            log.error("Erreur lors de la suppression de la ressource", e);
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Erreur lors de la suppression: " + e.getMessage());
        }
        return "redirect:/ressources";
    }
    
    /**
     * Afficher les détails d'une ressource
     */
    @GetMapping("/view/{id}")
    public String viewRessource(@PathVariable("id") String id, Model model,
                                RedirectAttributes redirectAttributes) {
        log.info("Affichage des détails de la ressource: {}", id);
        try {
            Ressource ressource = ressourceService.get(id);
            model.addAttribute("ressource", ressource);
            model.addAttribute("pageTitle", "Détails de la Ressource");
            return "ressource/view";
        } catch (Exception e) {
            log.error("Erreur lors de la récupération de la ressource", e);
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Ressource non trouvée: " + e.getMessage());
            return "redirect:/ressources";
        }
    }
    
    /**
     * Filtrer les ressources par nature
     */
    @GetMapping("/nature/{nature}")
    public String filterByNature(@PathVariable("nature") String nature, Model model) {
        log.info("Filtrage des ressources par nature: {}", nature);
        try {
            List<Ressource> ressources = ressourceService.getByNature(nature);
            model.addAttribute("ressources", ressources);
            model.addAttribute("pageTitle", "Ressources - Nature: " + nature);
            model.addAttribute("filterInfo", "Filtré par nature: " + nature);
            return "ressource/list";
        } catch (Exception e) {
            log.error("Erreur lors du filtrage par nature", e);
            model.addAttribute("errorMessage", "Erreur lors du filtrage: " + e.getMessage());
            return "ressource/list";
        }
    }
    
    /**
     * Filtrer les ressources par état
     */
    @GetMapping("/etat/{etat}")
    public String filterByEtat(@PathVariable("etat") boolean etat, Model model) {
        log.info("Filtrage des ressources par état: {}", etat);
        try {
            List<Ressource> ressources = ressourceService.getByEtat(etat);
            String etatLabel = etat ? "Disponibles" : "Non disponibles";
            model.addAttribute("ressources", ressources);
            model.addAttribute("pageTitle", "Ressources " + etatLabel);
            model.addAttribute("filterInfo", "Filtré par état: " + etatLabel);
            return "ressource/list";
        } catch (Exception e) {
            log.error("Erreur lors du filtrage par état", e);
            model.addAttribute("errorMessage", "Erreur lors du filtrage: " + e.getMessage());
            return "ressource/list";
        }
    }
}
