package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;

import java.time.LocalDate;
import java.util.List;
@Tag(name="Gestion De Reservations" ,description="CRUD")
@RestController
@AllArgsConstructor
public class ReservationController {
    private final IReservationService reservationService;
    @Operation(summary = "afficher tous Reservations")
    @GetMapping("/afficherToutesReservations")
    public List<Reservation> getAllReservation(){
        return reservationService.afficherAllReservation();
    }
    @Operation(summary = "ajouter une reservation")
    @PostMapping("/ajouterReservation")
    public Reservation ajouterReservation(@RequestBody Reservation reservation){
        return reservationService.ajouterReservation(reservation);
    }
    @Operation(summary = "modifier une reservation  ")
    @PutMapping("/modifierReservation")
    public Reservation modifierReservation(@RequestBody Reservation reservation){
        return reservationService.modifierReservation(reservation);
    }
    @Operation(summary = "afficher une reservation par id ")
    @GetMapping("/afficherReservation/{id}")
    public Reservation afficheReservation(@PathVariable Long id){
        return reservationService.afficherReservationById(id);
    }
    @Operation(summary = "supprimer une reservation par id")
    @DeleteMapping("/supprimerReservation/{id}")
    public void supprimerReservation(@PathVariable Long id){
        reservationService.supprimerReservation(id);
    }
    @Operation(summary = "14 - reservations dont le debut est apres une date")
    @GetMapping("/reservations/debut-apres")
    public List<Reservation> debutApres(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.debutApres(date);
    }
    @Operation(summary = "15 - reservations dont la fin est avant une date")
    @GetMapping("/reservations/fin-avant")
    public List<Reservation> finAvant(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.finAvant(date);
    }
    @Operation(summary = "JPQL 2 - reservations d'un client")
    @GetMapping("/reservations/client/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @Operation(summary = "JPQL 4 - nombre de reservations par client")
    @GetMapping("/reservations/count-par-client")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }
}