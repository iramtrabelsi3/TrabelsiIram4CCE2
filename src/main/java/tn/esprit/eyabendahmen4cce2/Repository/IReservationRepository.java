package tn.esprit.eyabendahmen4cce2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.eyabendahmen4cce2.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByClient_Email(String email);

    @Query("SELECT res FROM Reservation res WHERE res.dateDebut < :date")
    List<Reservation> afficherReservationsParDate(LocalDate date);
}