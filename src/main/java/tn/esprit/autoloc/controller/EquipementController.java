package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.service.IEquipementService;

import java.util.List;

@Tag(name = "Gestion De Equipements", description = "CRUD")
@RestController
@AllArgsConstructor
public class EquipementController {
    private final IEquipementService equipementService;

    @Operation(summary = "afficher tous les equipements")
    @GetMapping("/afficherTousEquipements")
    public List<Equipement> getAllEquipement(){
        return equipementService.afficherAllEquipement();
    }

    @Operation(summary = "ajouter un equipement")
    @PostMapping("/ajouterEquipement")
    public Equipement ajouterEquipement(@RequestBody Equipement equipement){
        return equipementService.ajouterEquipement(equipement);
    }

    @Operation(summary = "modifier un equipement")
    @PutMapping("/modifierEquipement")
    public Equipement modifierEquipement(@RequestBody Equipement equipement){
        return equipementService.modifierEquipement(equipement);
    }

    @Operation(summary = "afficher un equipement par id")
    @GetMapping("/afficherEquipement/{id}")
    public Equipement afficheEquipement(@PathVariable Long id){
        return equipementService.afficherEquipementById(id);
    }

    @Operation(summary = "supprimer un equipement par id")
    @DeleteMapping("/supprimerEquipement/{id}")
    public void supprimerEquipement(@PathVariable Long id){
        equipementService.supprimerEquipement(id);
    }
}