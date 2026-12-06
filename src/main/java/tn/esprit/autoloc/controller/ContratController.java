package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;

import java.util.List;

@Tag(name = "Gestion De Contrats", description = "CRUD")
@RestController
@AllArgsConstructor
public class ContratController {
    private final IContratService contratService;

    @Operation(summary = "afficher tous les contrats")
    @GetMapping("/afficherTousContrats")
    public List<Contrat> getAllContrat(){
        return contratService.afficherAllContrat();
    }

    @Operation(summary = "ajouter un contrat")
    @PostMapping("/ajouterContrat")
    public Contrat ajouterContrat(@RequestBody Contrat contrat){
        return contratService.ajouterContrat(contrat);
    }

    @Operation(summary = "modifier un contrat")
    @PutMapping("/modifierContrat")
    public Contrat modifierContrat(@RequestBody Contrat contrat){
        return contratService.modifierContrat(contrat);
    }

    @Operation(summary = "afficher un contrat par id")
    @GetMapping("/afficherContrat/{id}")
    public Contrat afficheContrat(@PathVariable Long id){
        return contratService.afficherContratById(id);
    }

    @Operation(summary = "supprimer un contrat par id")
    @DeleteMapping("/supprimerContrat/{id}")
    public void supprimerContrat(@PathVariable Long id){
        contratService.supprimerContrat(id);
    }
}