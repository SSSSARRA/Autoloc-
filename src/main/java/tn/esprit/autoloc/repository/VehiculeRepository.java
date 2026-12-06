package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {
    // Partie I
    List<Vehicule> findByMarque(String marque);                                  // 1
    List<Vehicule> findByStatut(StatutVehicule statut);                          // 3
    // Partie II
    List<Vehicule> findByMarqueContaining(String chaine);                        // 5
    List<Vehicule> findByModeleStartingWith(String chaine);                      // 6
    // Partie III
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);           // 8
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);              // 9
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);      // 10
    // Partie IV
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);  // 11
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2); // 12
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif); // 13
    // Partie VI
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut); // 17
    List<Vehicule> findByOrderByTarifJournalierDesc();
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    @Query("SELECT a.nom, COUNT(v) FROM Vehicule v JOIN v.agence a GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}
