package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public List<Reservation> retrieveAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation addReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public Reservation updateReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public Reservation retrieveReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reservation introuvable : " + id));
    }

    @Override
    public void removeReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    // Atelier 2 : Cascade OneToOne — sauvegarder une réservation avec son contrat
    // Grace au cascade CascadeType.ALL sur Contrat, le contrat est sauvegardé automatiquement
    @Override
    public Reservation addReservationWithContrat(Reservation r, Contrat c) {
        c.setReservation(r);
        r.setContrat(c);
        return reservationRepository.save(r);
    }

    @Override
    public List<Reservation> findByClient(Long idClient) {
        return reservationRepository.findByClientIdClient(idClient);
    }

    @Override
    public List<Reservation> findByVehicule(Long idVehicule) {
        return reservationRepository.findByVehiculeIdVehicule(idVehicule);
    }
}
