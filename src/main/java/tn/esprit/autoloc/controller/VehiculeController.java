package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.util.List;
@Tag(name="Gestion De Vehicules" ,description="CRUD")
@RestController
@AllArgsConstructor
public class VehiculeController {
    private final IVehiculeService vehiculeService;
    @Operation(summary = "afficher tous Vehicule")
    @GetMapping("/afficherTousVehicules")
    public List<Vehicule> getAllVehicule(){
        return vehiculeService.afficherAllVehicule();
    }
    ;@Operation(summary = "ajoute Vehicule")
    @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule){
        return vehiculeService.ajouterVehicule(vehicule);
    }
    @Operation(summary = "modifierVehicule")
    @PutMapping("/modifiervehicule")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule){
        return vehiculeService.modifierVehicule(vehicule);
    }
    @Operation(summary = "afficher Vehicule par id ")
    @GetMapping("/afficherVehicule/{id}")
    public Vehicule afficheVehicule(@PathVariable Long id){
        return vehiculeService.afficherVehiculeById(id);
    }
    @Operation(summary = "supprimer Vehicule")
    @DeleteMapping("/supprimerVehicule/{id}")
    public void supprimerVehicule(@PathVariable Long id){
        vehiculeService.supprimerVehicule(id);
    }
    @Operation(summary = "affecter un equipement a un vehicule")
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "desaffecter un equipement d'un vehicule")
    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
    @Operation(summary = "1 - vehicules par marque")
    @GetMapping("/vehicules/marque/{marque}")
    public List<Vehicule> parMarque(@PathVariable String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }
    @Operation(summary = "3 - vehicules disponibles")
    @GetMapping("/vehicules/disponibles")
    public List<Vehicule> disponibles() {
        return vehiculeService.rechercherDisponibles();
    }
    @Operation(summary = "5 - marque contient")
    @GetMapping("/vehicules/marque-contient")
    public List<Vehicule> marqueContient(@RequestParam String chaine) {
        return vehiculeService.rechercherMarqueContient(chaine);
    }
    @Operation(summary = "6 - modele commence par")
    @GetMapping("/vehicules/modele-commence-par")
    public List<Vehicule> modeleCommencePar(@RequestParam String chaine) {
        return vehiculeService.rechercherModeleCommencePar(chaine);
    }
    @Operation(summary = "8 - tarif superieur a 100")
    @GetMapping("/vehicules/tarif-sup-100")
    public List<Vehicule> tarifSup100() {
        return vehiculeService.tarifSuperieurA100();
    }
    @Operation(summary = "9 - tarif inferieur a 50")
    @GetMapping("/vehicules/tarif-inf-50")
    public List<Vehicule> tarifInf50() {
        return vehiculeService.tarifInferieurA50();
    }
    @Operation(summary = "10 - tarif superieur ou egal a 80")
    @GetMapping("/vehicules/tarif-supegal-80")
    public List<Vehicule> tarifSupEgal80() {
        return vehiculeService.tarifSuperieurOuEgalA80();
    }
    @Operation(summary = "11 - marque ET disponible")
    @GetMapping("/vehicules/marque-disponible/{marque}")
    public List<Vehicule> marqueEtDisponible(@PathVariable String marque) {
        return vehiculeService.rechercherMarqueEtDisponible(marque);
    }
    @Operation(summary = "12 - categorie SUV OU BERLINE")
    @GetMapping("/vehicules/suv-ou-berline")
    public List<Vehicule> suvOuBerline() {
        return vehiculeService.rechercherSuvOuBerline();
    }
    @Operation(summary = "13 - marque ET tarif inferieur a 100")
    @GetMapping("/vehicules/marque-tarif-inf-100/{marque}")
    public List<Vehicule> marqueTarifInf100(@PathVariable String marque) {
        return vehiculeService.rechercherMarqueEtTarifInferieurA100(marque);
    }
    @Operation(summary = "17 - disponibles tries par tarif croissant")
    @GetMapping("/vehicules/disponibles-tarif-asc")
    public List<Vehicule> disponiblesTarifAsc() {
        return vehiculeService.disponiblesTriesParTarifCroissant();
    }
    @Operation(summary = "18 - tous tries par tarif decroissant")
    @GetMapping("/vehicules/tarif-desc")
    public List<Vehicule> tarifDesc() {
        return vehiculeService.tousTriesParTarifDecroissant();
    }
    @Operation(summary = "JPQL 1 - vehicules d'une agence")
    @GetMapping("/vehicules/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @Operation(summary = "JPQL 3 - nombre de vehicules par agence")
    @GetMapping("/vehicules/count-par-agence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}