package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    Vehicule afficherVehiculeById(Long id);
    List<Vehicule> afficherAllVehicule();
    void supprimerVehicule(Long id);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> rechercherParMarque(String marque);                          // 1
    List<Vehicule> rechercherDisponibles();                                     // 3
    List<Vehicule> rechercherMarqueContient(String chaine);                     // 5
    List<Vehicule> rechercherModeleCommencePar(String chaine);                  // 6
    List<Vehicule> tarifSuperieurA100();                                        // 8
    List<Vehicule> tarifInferieurA50();                                         // 9
    List<Vehicule> tarifSuperieurOuEgalA80();                                   // 10
    List<Vehicule> rechercherMarqueEtDisponible(String marque);                 // 11
    List<Vehicule> rechercherSuvOuBerline();                                    // 12
    List<Vehicule> rechercherMarqueEtTarifInferieurA100(String marque);         // 13
    List<Vehicule> disponiblesTriesParTarifCroissant();                         // 17
    List<Vehicule> tousTriesParTarifDecroissant();
    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Object[]> countVehiculesByAgence();// 18
}