package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@AllArgsConstructor
public class VehiculeServiceImp implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;

    private final EquipementRepository equipementRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule afficherVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Vehicule> afficherAllVehicule() {
        return vehiculeRepository.findAll();
    }

    @Override
    public void supprimerVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }
    @Override

    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();
        // côté parent choisi (Vehicule)
        vehicule.getEquipements().add(equipement);
        // sauvegarde du côté propriétaire
        return vehiculeRepository.save(vehicule);
    }

    @Override

    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();
        Equipement equipement = equipementRepository.findById(idEquipement).get();
        // on enlève l'équipement du véhicule
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }
    @Scheduled(initialDelay = 5,fixedRate = 60,timeUnit = TimeUnit.SECONDS)
    public void actualiser(){
        List<Vehicule> v = vehiculeRepository.findAll();
        Integer nb=v.size();
        System.out.println("le nombre totle de vehicule "+nb);
        System.out.println("heure et date :" +LocalDateTime.now());
    }
    @Scheduled(cron = "0 0 9 * * MON")
    public void genererRapportVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        Integer nb = vehicules.size();

        System.out.println("===== Rapport des véhicules =====");
        System.out.println("Nombre total de véhicules : " + nb);
        System.out.println("Date et heure de génération : " + LocalDateTime.now());
    }
    @Override
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }
    @Override
    public List<Vehicule> rechercherDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }
    @Override
    public List<Vehicule> rechercherMarqueContient(String chaine) {
        return vehiculeRepository.findByMarqueContaining(chaine);
    }
    @Override
    public List<Vehicule> rechercherModeleCommencePar(String chaine) {
        return vehiculeRepository.findByModeleStartingWith(chaine);
    }
    @Override
    public List<Vehicule> tarifSuperieurA100() {
        return vehiculeRepository.findByTarifJournalierGreaterThan(new BigDecimal("100"));
    }
    @Override
    public List<Vehicule> tarifInferieurA50() {
        return vehiculeRepository.findByTarifJournalierLessThan(new BigDecimal("50"));
    }
    @Override
    public List<Vehicule> tarifSuperieurOuEgalA80() {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(new BigDecimal("80"));
    }
    @Override
    public List<Vehicule> rechercherMarqueEtDisponible(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }
    @Override
    public List<Vehicule> rechercherSuvOuBerline() {
        return vehiculeRepository.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }
    @Override
    public List<Vehicule> rechercherMarqueEtTarifInferieurA100(String marque) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, new BigDecimal("100"));
    }
    @Override
    public List<Vehicule> disponiblesTriesParTarifCroissant() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }
    @Override
    public List<Vehicule> tousTriesParTarifDecroissant() {
        return vehiculeRepository.findByOrderByTarifJournalierDesc();
    }
    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }
    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }

}