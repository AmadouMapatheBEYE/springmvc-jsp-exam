package com.groupeisi.controller;

import com.groupeisi.entities.Ressource;
import com.groupeisi.service.RessourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.Optional;

@Controller
@RequestMapping("/")
public class HomeController {
    
    @Autowired
    private RessourceService ressourceService;
    
    @GetMapping
    public String index(Model model) {
        model.addAttribute("message", "Bienvenue sur l'application Spring MVC !");
        model.addAttribute("titre", "Gestion des Ressources");
        return "index";
    }
    
    @GetMapping("/ressources")
    public String ressources(Model model) {
        model.addAttribute("titre", "Liste des Ressources");
        try {
            model.addAttribute("ressources", ressourceService.getAllRessources());
        } catch (Exception e) {
            model.addAttribute("error", "Erreur de base de données : " + e.getMessage());
        }
        return "ressources/index";
    }
    
    @GetMapping("/ressources/create")
    public String createForm(Model model) {
        model.addAttribute("titre", "Nouvelle Ressource");
        model.addAttribute("ressource", new Ressource());
        return "ressources/form";
    }
    
    @PostMapping("/ressources/create")
    public String createRessource(@Valid @ModelAttribute Ressource ressource, 
                                  BindingResult result, 
                                  RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "ressources/form";
        }
        
        try {
            ressourceService.createRessource(ressource);
            redirectAttributes.addFlashAttribute("success", "Ressource créée avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la création : " + e.getMessage());
        }
        
        return "redirect:/ressources";
    }
    
    @GetMapping("/ressources/edit/{id}")
    public String editForm(@PathVariable String id, Model model) {
        Optional<Ressource> ressource = ressourceService.getRessourceById(id);
        if (!ressource.isPresent()) {
            return "redirect:/ressources";
        }
        
        model.addAttribute("titre", "Modifier Ressource");
        model.addAttribute("ressource", ressource.get());
        return "ressources/form";
    }
    
    @PostMapping("/ressources/edit/{id}")
    public String updateRessource(@PathVariable String id,
                                  @Valid @ModelAttribute Ressource ressource,
                                  BindingResult result,
                                  RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "ressources/form";
        }
        
        try {
            ressourceService.updateRessource(id, ressource);
            redirectAttributes.addFlashAttribute("success", "Ressource modifiée avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la modification : " + e.getMessage());
        }
        
        return "redirect:/ressources";
    }
    
    @PostMapping("/ressources/delete/{id}")
    public String deleteRessource(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            ressourceService.deleteRessource(id);
            redirectAttributes.addFlashAttribute("success", "Ressource supprimée avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression : " + e.getMessage());
        }
        
        return "redirect:/ressources";
    }
    
    @PostMapping("/ressources/toggle/{id}")
    public String toggleEtat(@PathVariable String id, RedirectAttributes redirectAttributes) {
        try {
            ressourceService.toggleEtat(id);
            redirectAttributes.addFlashAttribute("success", "État modifié avec succès !");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors du changement d'état : " + e.getMessage());
        }
        
        return "redirect:/ressources";
    }
}