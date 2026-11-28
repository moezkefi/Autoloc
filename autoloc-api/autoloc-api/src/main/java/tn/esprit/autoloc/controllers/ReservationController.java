package tn.esprit.autoloc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    @GetMapping
    public ResponseEntity<List<Reservation>> getAllReservations() {
        return ResponseEntity.ok(reservationService.retrieveAllReservations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservationById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.retrieveReservation(id));
    }

    @GetMapping("/client/{idClient}")
    public ResponseEntity<List<Reservation>> getByClient(@PathVariable Long idClient) {
        return ResponseEntity.ok(reservationService.findByClient(idClient));
    }

    @GetMapping("/vehicule/{idVehicule}")
    public ResponseEntity<List<Reservation>> getByVehicule(@PathVariable Long idVehicule) {
        return ResponseEntity.ok(reservationService.findByVehicule(idVehicule));
    }

    @PostMapping
    public ResponseEntity<Reservation> addReservation(@RequestBody Reservation reservation) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.addReservation(reservation));
    }

    // Atelier 2 : Cascade OneToOne — créer une réservation avec son contrat
    @PostMapping("/avec-contrat")
    public ResponseEntity<Reservation> addReservationWithContrat(@RequestBody Reservation reservation) {
        if (reservation.getContrat() == null) {
            throw new IllegalArgumentException("Un contrat est requis pour cette opération.");
        }
        Reservation saved = reservationService.addReservationWithContrat(reservation, reservation.getContrat());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping
    public ResponseEntity<Reservation> updateReservation(@RequestBody Reservation reservation) {
        return ResponseEntity.ok(reservationService.updateReservation(reservation));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id) {
        reservationService.removeReservation(id);
        return ResponseEntity.noContent().build();
    }
}
