package tn.esprit.eyabendahmen4cce2.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.eyabendahmen4cce2.Domain.Agence;
import tn.esprit.eyabendahmen4cce2.Domain.CategorieVehicule;
import tn.esprit.eyabendahmen4cce2.Domain.Equipement;
import tn.esprit.eyabendahmen4cce2.Domain.Reservation;
import tn.esprit.eyabendahmen4cce2.Domain.StatutVehicule;
import tn.esprit.eyabendahmen4cce2.Domain.Vehicule;
import tn.esprit.eyabendahmen4cce2.Repository.IAgenceRepository;
import tn.esprit.eyabendahmen4cce2.Repository.IEquipementRepository;
import tn.esprit.eyabendahmen4cce2.Repository.IReservationRepository;
import tn.esprit.eyabendahmen4cce2.Repository.IVehiculeRepository;
import tn.esprit.eyabendahmen4cce2.Services.IVehiculeServices;
import tn.esprit.eyabendahmen4cce2.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.eyabendahmen4cce2.web.dto.VehiculeRequestDTO;
import tn.esprit.eyabendahmen4cce2.web.dto.VehiculeResponseDTO;
import tn.esprit.eyabendahmen4cce2.web.dto.VehiculeResumeDTO;
import tn.esprit.eyabendahmen4cce2.web.exception.BusinessException;
import tn.esprit.eyabendahmen4cce2.web.exception.ResourceNotFoundException;
import tn.esprit.eyabendahmen4cce2.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class VehiculeServices implements IVehiculeServices {

    private final IVehiculeRepository iVehiculeRepository;
    private final IAgenceRepository iAgenceRepository;
    private final IEquipementRepository iEquipementRepository;
    private final IReservationRepository iReservationRepository;
    private final VehiculeMapper vehiculeMapper;

    // ---------- Méthodes existantes ----------

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehicule(Long id) {
        return iVehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("vehicle not found"));
    }

    @Override
    public Vehicule updateVehicule(Long id, Vehicule vehicule) {
        vehicule.setIdVehicule(id);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        iVehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAll() {
        return iVehiculeRepository.findAll();
    }

    @Override
    public Vehicule assignToAgence(long idVehicule, long idAgence) {
        Vehicule vehicule = getVehicule(idVehicule);
        Agence agence = iAgenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("agency not found"));
        // affectation
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignToAgence(long idVehicule, long idAgence) {
        Vehicule vehicule = getVehicule(idVehicule);
        Agence agence = iAgenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("agency not found"));
        // affectation
        vehicule.setAgence(null);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule addVehiculeandAssigneToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = iAgenceRepository.findById(idAgence).orElseThrow(() -> new EntityNotFoundException("ag not found"));
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO getVehiculeDTO(Long id) {
        return findById(id);
    }

    @Override
    public List<Vehicule> affricherVehiculeByCategorie(CategorieVehicule categorie) {
        return iVehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> afficherCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return List.of();
    }

    @Override
    public List<Vehicule> listerVehiculesCategorieEtTarif(CategorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return iVehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, min, max);
    }

    @Override
    public Vehicule assignToEquipments(long idVehicule, long idEquipement) {
        Vehicule vehicule = getVehicule(idVehicule);
        Equipement equipement = iEquipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("equipment not found"));
        vehicule.getEquipements().add(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignToEquipments(long idVehicule, long idEquipement) {
        Vehicule vehicule = getVehicule(idVehicule);
        Equipement equipement = iEquipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("equipment not found"));
        vehicule.getEquipements().remove(equipement);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> vehiculesReservesParClient(String email) {
        return iReservationRepository.findByClient_Email(email).stream()
                .map(Reservation::getVehicule)
                .filter(Objects::nonNull)
                .distinct()
                .map(vehiculeMapper::toResumeDto)
                .toList();
    }

    // ---------- Atelier : DTO ----------

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO findById(Long id) {
        // J7 : agence et équipements chargés en une seule requête
        Vehicule vehicule = iVehiculeRepository.findByIdAvecEquipements(id)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule introuvable : " + id));
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findAll());
    }

    @Override
    @Transactional
    public VehiculeResponseDTO create(VehiculeRequestDTO dto) {
        if (iVehiculeRepository.existsByImmatriculation(dto.immatriculation())) {
            throw new BusinessException("Immatriculation déjà utilisée : " + dto.immatriculation());
        }
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        Agence agence = iAgenceRepository.findById(dto.agenceId())
                .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable : " + dto.agenceId()));
        vehicule.setAgence(agence);
        // le builder Lombok ne renseigne pas l'initialisation de la collection
        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new HashSet<>());
        }
        return vehiculeMapper.toDto(iVehiculeRepository.save(vehicule));
    }

    // ---------- Atelier : Keywords ----------

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> rechercherParMarque(String marque) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByMarque(marque));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> rechercherParCategorieEtStatut(CategorieVehicule categorie, StatutVehicule statut) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByCategorieAndStatut(categorie, statut));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> rechercherParTarif(BigDecimal min, BigDecimal max) {
        return vehiculeMapper.toResumeDtoList(
                iVehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> rechercherParModele(String motCle) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByModeleContainingIgnoreCase(motCle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> rechercherParCategories(List<CategorieVehicule> categories) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByCategorieIn(categories));
    }

    @Override
    @Transactional(readOnly = true)
    public boolean immatriculationExiste(String immatriculation) {
        return iVehiculeRepository.existsByImmatriculation(immatriculation);
    }

    @Override
    @Transactional(readOnly = true)
    public long compterParStatut(StatutVehicule statut) {
        return iVehiculeRepository.countByStatut(statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> troisMoinsChers() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findTop3ByOrderByTarifJournalierAsc());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> rechercherParAgence(Long agenceId) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByAgence_IdAgence(agenceId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> rechercherSansAgence() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByAgenceIsNull());
    }

    // ---------- Atelier : jointures ----------

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> rechercherParVilleAgence(String ville) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByVilleAgence(ville));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> rechercherParEquipement(String libelle) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findByEquipement(libelle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> rechercherAvecAuMoinsNEquipements(long n) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findAvecAuMoinsNEquipements(n));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> rechercherReservesParClientId(Long clientId) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findReservesParClient(clientId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> rechercherJamaisReserves() {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findJamaisReserves());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> rechercherEnMaintenanceLe(LocalDate date) {
        return vehiculeMapper.toResumeDtoList(iVehiculeRepository.findEnMaintenanceLe(date));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NbVehiculesAgenceDTO> statistiquesParAgence() {
        return iVehiculeRepository.compterParAgence();
    }
}
