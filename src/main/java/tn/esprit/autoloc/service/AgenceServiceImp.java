package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;


@Service
@AllArgsConstructor
public class AgenceServiceImp implements IAgenceService {
    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence afficherAgenceById(Long id) {
        return agenceRepository.findById(id).orElse(null);
    }

    @Override
    public List<Agence> afficherAllAgence() {
        return agenceRepository.findAll();
    }

    @Override
    public void supprimerAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        agenceRepository.save(agence);
        agence.getVehicules().forEach(
                vehicule -> {
                    vehicule.setAgence(agence);
                    vehiculeRepository.save(vehicule);
                }
        );
        return agence;
    }
    @Scheduled(fixedDelay =2,timeUnit = TimeUnit.MINUTES)
    public void suivreNombreAgences(){
        List<Agence> a = agenceRepository.findAll();
        Integer nb=a.size();
        System.out.println("le nombre totle des agences "+nb);
        System.out.println("heure et date :" + LocalDateTime.now());
    }
    @Override
    public List<Agence> rechercherParVille(String ville) {
        return agenceRepository.findByVille(ville);
    }
    @Override
    public List<Agence> rechercherNomSeTerminePar(String chaine) {
        return agenceRepository.findByNomEndingWith(chaine);
    }


}