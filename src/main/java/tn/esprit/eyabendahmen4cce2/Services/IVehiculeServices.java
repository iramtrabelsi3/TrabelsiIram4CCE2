package tn.esprit.eyabendahmen4cce2.Services;

import tn.esprit.eyabendahmen4cce2.Domain.CategorieVehicule;
import tn.esprit.eyabendahmen4cce2.Domain.StatutVehicule;
import tn.esprit.eyabendahmen4cce2.Domain.Vehicule;
import tn.esprit.eyabendahmen4cce2.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.eyabendahmen4cce2.web.dto.VehiculeRequestDTO;
import tn.esprit.eyabendahmen4cce2.web.dto.VehiculeResponseDTO;
import tn.esprit.eyabendahmen4cce2.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeServices {

    // ---------- Méthodes existantes ----------
    Vehicule addVehicule(Vehicule vehicule);

    Vehicule getVehicule(Long id);

    Vehicule updateVehicule(Long id, Vehicule vehicule);

    void deleteVehicule(Long id);

    List<Vehicule> getAll();

    Vehicule assignToAgence(long idVehicule, long idAgence);

    List<Vehicule> affricherVehiculeByCategorie(CategorieVehicule categorie);

    List<Vehicule> afficherCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    Vehicule assignToEquipments(long idVehicule, long idEquipement);

    Vehicule unassignToEquipments(long idVehicule, long idEquipement);

    Vehicule unassignToAgence(long idVehicule, long idAgence);

    Vehicule addVehiculeandAssigneToAgence(Vehicule vehicule, Long idAgence);

    VehiculeResponseDTO getVehiculeDTO(Long id);

    List<Vehicule> listerVehiculesCategorieEtTarif(CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    List<VehiculeResumeDTO> vehiculesReservesParClient(String email);

    // ---------- Atelier : DTO ----------
    VehiculeResponseDTO findById(Long id);

    List<VehiculeResumeDTO> findAll();

    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    // ---------- Atelier : Keywords ----------
    List<VehiculeResumeDTO> rechercherParMarque(String marque);

    List<VehiculeResumeDTO> rechercherParCategorieEtStatut(CategorieVehicule categorie, StatutVehicule statut);

    List<VehiculeResumeDTO> rechercherParTarif(BigDecimal min, BigDecimal max);

    List<VehiculeResumeDTO> rechercherParModele(String motCle);

    List<VehiculeResumeDTO> rechercherParCategories(List<CategorieVehicule> categories);

    boolean immatriculationExiste(String immatriculation);

    long compterParStatut(StatutVehicule statut);

    List<VehiculeResumeDTO> troisMoinsChers();

    List<VehiculeResumeDTO> rechercherParAgence(Long agenceId);

    List<VehiculeResumeDTO> rechercherSansAgence();

    // ---------- Atelier : jointures ----------
    List<VehiculeResumeDTO> rechercherParVilleAgence(String ville);

    List<VehiculeResumeDTO> rechercherParEquipement(String libelle);

    List<VehiculeResumeDTO> rechercherAvecAuMoinsNEquipements(long n);

    List<VehiculeResumeDTO> rechercherReservesParClientId(Long clientId);

    List<VehiculeResumeDTO> rechercherJamaisReserves();

    List<VehiculeResumeDTO> rechercherEnMaintenanceLe(LocalDate date);

    List<NbVehiculesAgenceDTO> statistiquesParAgence();
}
