package tn.esprit.eyabendahmen4cce2.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.eyabendahmen4cce2.Domain.Reservation;
import tn.esprit.eyabendahmen4cce2.Repository.IReservationRepository;
import tn.esprit.eyabendahmen4cce2.Services.IReservationServices;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServices implements IReservationServices {

    private final IReservationRepository iReservationRepository;

    @Override
    public Reservation addReservation(Reservation reservation) {
        return iReservationRepository.save(reservation);
    }

    @Override
    public Reservation getReservation(Long id) {
        return iReservationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("reservation not found"));
    }

    @Override
    public Reservation updateReservation(Long id, Reservation reservation) {
        reservation.setIdReservation(id);
        return iReservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(Long id) {
        iReservationRepository.deleteById(id);
    }

    @Override
    public List<Reservation> getAll() {
        return iReservationRepository.findAll();
    }

    @Override
    public List<Reservation> listReservationByDate(LocalDate date) {
        return iReservationRepository.afficherReservationsParDate(date);
    }
}