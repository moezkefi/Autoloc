package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Contrat;

import java.util.List;

public interface IReservationService {
    List<Reservation> retrieveAllReservations();
    Reservation addReservation(Reservation r);
    Reservation updateReservation(Reservation r);
    Reservation retrieveReservation(Long id);
    void removeReservation(Long id);
    // Atelier 2 : ajouter une réservation avec son contrat (cascade OneToOne)
    Reservation addReservationWithContrat(Reservation r, Contrat c);
    List<Reservation> findByClient(Long idClient);
    List<Reservation> findByVehicule(Long idVehicule);
}
