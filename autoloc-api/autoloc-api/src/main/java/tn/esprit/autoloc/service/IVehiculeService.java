package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

public interface IVehiculeService {
    List<Vehicule> retrieveAllVehicules();
    Vehicule addVehicule(Vehicule v);
    Vehicule updateVehicule(Vehicule v);
    Vehicule retrieveVehicule(Long id);
    void removeVehicule(Long id);
    List<Vehicule> findByStatut(StatutVehicule statut);
    // Atelier 2 : affecter un équipement à un véhicule (ManyToMany)
    Vehicule affecterEquipementAVehicule(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipementDeVehicule(Long idVehicule, Long idEquipement);
}
