package tn.esprit.eyabendahmen4cce2.Services;

import tn.esprit.eyabendahmen4cce2.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationServices {
    Reservation addReservation (Reservation Reservation);
    Reservation getReservation(Long id);
    Reservation updateReservation (Long id , Reservation Reservation);
    void deleteReservation (Long id);
    List<Reservation> getAll();
    List<Reservation> listReservationByDate(LocalDate date);
}
