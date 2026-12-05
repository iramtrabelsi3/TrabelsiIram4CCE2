package tn.esprit.eyabendahmen4cce2.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.eyabendahmen4cce2.Domain.Reservation;
import tn.esprit.eyabendahmen4cce2.Services.IReservationServices;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("Reservations")
public class ReservationController {

    private final IReservationServices iReservationServices;

    @PostMapping("add")
    Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return iReservationServices.addReservation(reservation);
    }

    @GetMapping("{id}")
    Reservation getReservation(@PathVariable Long id) {
        return iReservationServices.getReservation(id);
    }

    @PutMapping("{id}")
    Reservation modifierReservation(@PathVariable Long id, @RequestBody Reservation reservation) {
        return iReservationServices.updateReservation(id, reservation);
    }

    @DeleteMapping("{id}")
    void supprimerReservation(@PathVariable Long id) {
        iReservationServices.deleteReservation(id);
    }

    @GetMapping
    List<Reservation> afficherReservations() {
        return iReservationServices.getAll();
    }

    @GetMapping("/getByDate/{date}")
    List<Reservation> afficherReservationsParDate(@PathVariable LocalDate date) {
        return iReservationServices.listReservationByDate(date);
    }
}