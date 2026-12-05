package tn.esprit.eyabendahmen4cce2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.eyabendahmen4cce2.Domain.Agence;

import java.util.Optional;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
    Optional<Agence> findByNom(String nom);
}
