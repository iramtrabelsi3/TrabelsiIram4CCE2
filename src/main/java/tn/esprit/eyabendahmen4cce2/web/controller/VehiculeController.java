package tn.esprit.eyabendahmen4cce2.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.eyabendahmen4cce2.Domain.CategorieVehicule;
import tn.esprit.eyabendahmen4cce2.Domain.StatutVehicule;
import tn.esprit.eyabendahmen4cce2.Domain.Vehicule;
import tn.esprit.eyabendahmen4cce2.Services.IVehiculeServices;
import tn.esprit.eyabendahmen4cce2.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.eyabendahmen4cce2.web.dto.VehiculeRequestDTO;
import tn.esprit.eyabendahmen4cce2.web.dto.VehiculeResponseDTO;
import tn.esprit.eyabendahmen4cce2.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Tag(name = "VehiculeEya", description = "Gestion : vehicule")
@RestController
@RequiredArgsConstructor
@RequestMapping("vehicules")
public class VehiculeController {

    private final IVehiculeServices iVehiculeServices;

    // ---------- Existant (entités) ----------

    @Operation(summary = "Liste : Vehicule")
    @PostMapping("add")
    Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return iVehiculeServices.addVehicule(vehicule);
    }

    @PutMapping("{id}")
    Vehicule modifierVehiculr(@PathVariable long id, @RequestBody Vehicule vehicule) {
        return iVehiculeServices.updateVehicule(id, vehicule);
    }

    @DeleteMapping("{id}")
    void supprimerVehicule(@PathVariable long id) {
        iVehiculeServices.deleteVehicule(id);
    }

    @PutMapping("assignToAgence/{idVehicule}/{idAgence}")
    Vehicule assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehiculeServices.assignToAgence(idVehicule, idAgence);
    }

    @PutMapping("unassignToAgence/{idVehicule}/{idAgence}")
    Vehicule unassignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehiculeServices.unassignToAgence(idVehicule, idAgence);
    }

    @PutMapping("assignToEquipments/{idVehicule}/{idEquipement}")
    Vehicule assignToEquipments(@PathVariable long idVehicule, @PathVariable long idEquipement) {
        return iVehiculeServices.assignToEquipments(idVehicule, idEquipement);
    }

    @PutMapping("unassignToEquipments/{idVehicule}/{idEquipement}")
    Vehicule unassignToEquipments(@PathVariable long idVehicule, @PathVariable long idEquipement) {
        return iVehiculeServices.unassignToEquipments(idVehicule, idEquipement);
    }

    @PostMapping("/addVehiculeandAssigneToAgence/{idAgence}")
    Vehicule addVehiculeandAssigneToAgence(@RequestBody Vehicule vehicule, @PathVariable Long idAgence) {
        return iVehiculeServices.addVehiculeandAssigneToAgence(vehicule, idAgence);
    }

    @GetMapping("/getDto/{idVhicule}")
    VehiculeResponseDTO getVehiculeDTO(@PathVariable Long idVhicule) {
        return iVehiculeServices.getVehiculeDTO(idVhicule);
    }

    @GetMapping("ListerVehiculeCategorie/{categorie}")
    List<Vehicule> listerVehiculeCategorie(@PathVariable("categorie") CategorieVehicule categorie) {
        return iVehiculeServices.affricherVehiculeByCategorie(categorie);
    }

    @GetMapping("listervehiculesCategorieandtarif/{categorie}/{min}/{max}")
    List<Vehicule> listerVehiculesCategorieEtTarif(@PathVariable("categorie") CategorieVehicule categorie,
                                                   @RequestParam("min") BigDecimal min,
                                                   @RequestParam("max") BigDecimal max) {
        return iVehiculeServices.listerVehiculesCategorieEtTarif(categorie, min, max);
    }

    @GetMapping("reservesParClient/{email}")
    List<VehiculeResumeDTO> vehiculesReservesParClient(@PathVariable String email) {
        return iVehiculeServices.vehiculesReservesParClient(email);
    }

    // ---------- Atelier : DTO ----------

    @Operation(summary = "Détail : Vehicule (DTO)")
    @GetMapping("{id}")
    VehiculeResponseDTO getVehicule(@PathVariable Long id) {
        return iVehiculeServices.findById(id);
    }

    @Operation(summary = "Liste : Vehicule (résumé)")
    @GetMapping
    List<VehiculeResumeDTO> getAllVehicules() {
        return iVehiculeServices.findAll();
    }

    @Operation(summary = "Création : Vehicule (validée)")
    @PostMapping
    ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(iVehiculeServices.create(dto));
    }

    // ---------- Atelier : Keywords ----------

    @GetMapping("recherche/marque/{marque}")
    List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return iVehiculeServices.rechercherParMarque(marque);
    }

    @GetMapping("recherche/categorie/{categorie}/statut/{statut}")
    List<VehiculeResumeDTO> findByCategorieEtStatut(@PathVariable CategorieVehicule categorie,
                                                    @PathVariable StatutVehicule statut) {
        return iVehiculeServices.rechercherParCategorieEtStatut(categorie, statut);
    }

    @GetMapping("recherche/tarif/{min}/{max}")
    List<VehiculeResumeDTO> findByTarif(@PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return iVehiculeServices.rechercherParTarif(min, max);
    }

    @GetMapping("recherche/modele/{motCle}")
    List<VehiculeResumeDTO> findByModele(@PathVariable String motCle) {
        return iVehiculeServices.rechercherParModele(motCle);
    }

    @GetMapping("recherche/categories")
    List<VehiculeResumeDTO> findByCategories(@RequestParam("categories") List<CategorieVehicule> categories) {
        return iVehiculeServices.rechercherParCategories(categories);
    }

    @GetMapping("recherche/immatriculation/{immatriculation}/existe")
    boolean immatriculationExiste(@PathVariable String immatriculation) {
        return iVehiculeServices.immatriculationExiste(immatriculation);
    }

    @GetMapping("recherche/statut/{statut}/total")
    long compterParStatut(@PathVariable StatutVehicule statut) {
        return iVehiculeServices.compterParStatut(statut);
    }

    @GetMapping("recherche/moins-cheres")
    List<VehiculeResumeDTO> troisMoinsChers() {
        return iVehiculeServices.troisMoinsChers();
    }

    @GetMapping("recherche/agence/{agenceId}")
    List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return iVehiculeServices.rechercherParAgence(agenceId);
    }

    @GetMapping("recherche/sans-agence")
    List<VehiculeResumeDTO> findSansAgence() {
        return iVehiculeServices.rechercherSansAgence();
    }

    // ---------- Atelier : jointures ----------

    @GetMapping("ville/{ville}")
    List<VehiculeResumeDTO> findByVille(@PathVariable String ville) {
        return iVehiculeServices.rechercherParVilleAgence(ville);
    }

    @GetMapping("equipement/{libelle}")
    List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return iVehiculeServices.rechercherParEquipement(libelle);
    }

    @GetMapping("equipements/minimum/{n}")
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable long n) {
        return iVehiculeServices.rechercherAvecAuMoinsNEquipements(n);
    }

    @GetMapping("clients/{clientId}/reserves")
    List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return iVehiculeServices.rechercherReservesParClientId(clientId);
    }

    @GetMapping("recherche/jamais-reserves")
    List<VehiculeResumeDTO> findJamaisReserves() {
        return iVehiculeServices.rechercherJamaisReserves();
    }

    @GetMapping("maintenance/{date}")
    List<VehiculeResumeDTO> findEnMaintenanceLe(@PathVariable LocalDate date) {
        return iVehiculeServices.rechercherEnMaintenanceLe(date);
    }

    @GetMapping("statistiques/par-agence")
    List<NbVehiculesAgenceDTO> statistiquesParAgence() {
        return iVehiculeServices.statistiquesParAgence();
    }
}
