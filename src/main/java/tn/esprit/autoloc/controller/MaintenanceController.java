package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.IMaintenanceService;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Gestion De Maintenances", description = "CRUD")
@RestController
@AllArgsConstructor
public class MaintenanceController {
    private final IMaintenanceService maintenanceService;

    @Operation(summary = "afficher toutes les maintenances")
    @GetMapping("/afficherToutesMaintenances")
    public List<Maintenance> getAllMaintenance(){
        return maintenanceService.afficherAllMaintenance();
    }

    @Operation(summary = "ajouter une maintenance")
    @PostMapping("/ajouterMaintenance")
    public Maintenance ajouterMaintenance(@RequestBody Maintenance maintenance){
        return maintenanceService.ajouterMaintenance(maintenance);
    }

    @Operation(summary = "modifier une maintenance")
    @PutMapping("/modifierMaintenance")
    public Maintenance modifierMaintenance(@RequestBody Maintenance maintenance){
        return maintenanceService.modifierMaintenance(maintenance);
    }

    @Operation(summary = "afficher une maintenance par id")
    @GetMapping("/afficherMaintenance/{id}")
    public Maintenance afficheMaintenance(@PathVariable Long id){
        return maintenanceService.afficherMaintenanceById(id);
    }

    @Operation(summary = "supprimer une maintenance par id")
    @DeleteMapping("/supprimerMaintenance/{id}")
    public void supprimerMaintenance(@PathVariable Long id){
        maintenanceService.supprimerMaintenance(id);
    }
    @Operation(summary = "16 - maintenances dont la fin est entre deux dates")
    @GetMapping("/maintenances/fin-entre")
    public List<Maintenance> finEntre(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return maintenanceService.finEntre(debut, fin);
    }
}