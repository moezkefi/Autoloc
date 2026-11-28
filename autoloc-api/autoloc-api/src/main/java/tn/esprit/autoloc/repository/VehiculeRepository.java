package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {
    // Trouver les véhicules par statut (ex: DISPONIBLE)
    List<Vehicule> findByStatut(StatutVehicule statut);
    // Trouver les véhicules d'une agence
    List<Vehicule> findByAgenceIdAgence(Long idAgence);
}
