package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;

import java.util.List;

public interface IReservationService {

    Reservation create(Reservation reservation);

    Reservation findById(Long id);

    List<Reservation> findAll();

    Reservation update(Long id, Reservation reservation);

    void deleteById(Long id);

    Reservation addReservationWithContrat(Reservation reservation, Contrat contrat);

    List<Reservation> findByClient(Long idClient);

    List<Reservation> findByVehicule(Long idVehicule);
}
