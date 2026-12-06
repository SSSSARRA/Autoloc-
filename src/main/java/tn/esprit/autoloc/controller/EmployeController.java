package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.IEmployeService;

import java.util.List;

@Tag(name = "Gestion De Employes", description = "CRUD")
@RestController
@AllArgsConstructor
public class EmployeController {
    private final IEmployeService employeService;

    @Operation(summary = "afficher tous les employes")
    @GetMapping("/afficherTousEmployes")
    public List<Employe> getAllEmploye(){
        return employeService.afficherAllEmploye();
    }

    @Operation(summary = "ajouter un employe")
    @PostMapping("/ajouterEmploye")
    public Employe ajouterEmploye(@RequestBody Employe employe){
        return employeService.ajouterEmploye(employe);
    }

    @Operation(summary = "modifier un employe")
    @PutMapping("/modifierEmploye")
    public Employe modifierEmploye(@RequestBody Employe employe){
        return employeService.modifierEmploye(employe);
    }

    @Operation(summary = "afficher un employe par id")
    @GetMapping("/afficherEmploye/{id}")
    public Employe afficheEmploye(@PathVariable Long id){
        return employeService.afficherEmployeById(id);
    }

    @Operation(summary = "supprimer un employe par id")
    @DeleteMapping("/supprimerEmploye/{id}")
    public void supprimerEmploye(@PathVariable Long id){
        employeService.supprimerEmploye(id);
    }

    @Operation(summary = "desaffecter un employe de son agence")
    @PutMapping("/desaffecterEmploye/{idEmploye}")
    public Employe desaffecterEmploye(@PathVariable Long idEmploye) {
        return employeService.desaffecterEmploye(idEmploye);
    }

    @Operation(summary = "affecter un employe a une agence")
    @PutMapping("/affecterEmploye/{idEmploye}/{idAgence}")
    public Employe affecterEmploye(@PathVariable Long idEmploye, @PathVariable Long idAgence) {
        return employeService.affecterEmploye(idEmploye, idAgence);
    }
}