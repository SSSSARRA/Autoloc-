package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.service.IPaiementService;

import java.util.List;
@Tag(name="Gestion De Paiements" ,description="CRUD")

@RestController
@AllArgsConstructor
public class PaiementController {
    private final IPaiementService paiementService;
    @Operation(summary = "afficher tous Paiements")
    @GetMapping("/afficherTousPaiements")
    public List<Paiement> getAllPaiement(){
        return paiementService.afficherAllPaiement();
    }
    @Operation(summary = "ajouter un Paiement")
    @PostMapping("/ajouterPaiement")
    public Paiement ajouterPaiement(@RequestBody Paiement paiement){
        return paiementService.ajouterPaiement(paiement);
    }
    @Operation(summary = "modifier un Paiement")
    @PutMapping("/modifierPaiement")
    public Paiement modifierPaiement(@RequestBody Paiement paiement){
        return paiementService.modifierPaiement(paiement);
    }
    @Operation(summary = "afficher un Paiement par id ")
    @GetMapping("/afficherPaiement/{id}")
    public Paiement affichePaiement(@PathVariable Long id){
        return paiementService.afficherPaiementById(id);
    }
    @Operation(summary = "supprimer un Paiement par id ")
    @DeleteMapping("/supprimerPaiement/{id}")
    public void supprimerPaiement(@PathVariable Long id){
        paiementService.supprimerPaiement(id);
    }
}