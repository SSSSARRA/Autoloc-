package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@Tag(name = "Gestion De Agences", description = "CRUD")
@RestController
@AllArgsConstructor
public class AgenceController {
    private final IAgenceService agenceService;

    @Operation(summary = "afficher toutes les agences")
    @GetMapping("/afficherToutesAgences")
    public List<Agence> getAllAgence(){
        return agenceService.afficherAllAgence();
    }

    @Operation(summary = "ajouter une agence")
    @PostMapping("/ajouterAgence")
    public Agence ajouterAgence(@RequestBody Agence agence){
        return agenceService.ajouterAgence(agence);
    }

    @Operation(summary = "modifier une agence")
    @PutMapping("/modifieragence")
    public Agence modifierAgence(@RequestBody Agence agence){
        return agenceService.modifierAgence(agence);
    }

    @Operation(summary = "afficher une agence par id")
    @GetMapping("/afficherAgence/{id}")
    public Agence afficheAgence(@PathVariable Long id){
        return agenceService.afficherAgenceById(id);
    }

    @Operation(summary = "supprimer une agence par id")
    @DeleteMapping("/supprimerAgence/{id}")
    public void supprimerAgence(@PathVariable Long id){
        agenceService.supprimerAgence(id);
    }
    @Operation(summary = "ajouter une agence et affecter ses vehicules")
    @PostMapping("/ajouterAgenceEtAffecterVehicules")
    public Agence ajouterAgenceEtAffecterVehicules(@RequestBody Agence agence) {
        return agenceService.ajouterAgenceEtAffecterVehicules(agence);
    }
    @Operation(summary = "4 - agences par ville")
    @GetMapping("/agences/ville/{ville}")
    public List<Agence> parVille(@PathVariable String ville) {
        return agenceService.rechercherParVille(ville);
    }
    @Operation(summary = "7 - nom se termine par")
    @GetMapping("/agences/nom-se-termine-par")
    public List<Agence> nomSeTerminePar(@RequestParam String chaine) {
        return agenceService.rechercherNomSeTerminePar(chaine);
    }
}