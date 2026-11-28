package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
@Tag(name = "Réservations", description = "Gestion des réservations de véhicules")
public class ReservationController {

    private final IReservationService reservationService;

    @Operation(summary = "Lister les réservations")
    @ApiResponse(responseCode = "200", description = "Liste des réservations")
    @GetMapping
    public List<Reservation> findAll() {
        return reservationService.findAll();
    }

    @Operation(summary = "Consulter une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Réservation trouvée"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    })
    @GetMapping("/{id}")
    public Reservation findById(@Parameter(description = "Identifiant de la réservation") @PathVariable Long id) {
        return reservationService.findById(id);
    }

    @Operation(summary = "Lister les réservations d'un client")
    @ApiResponse(responseCode = "200", description = "Réservations du client")
    @GetMapping("/client/{idClient}")
    public List<Reservation> findByClient(@Parameter(description = "Identifiant du client") @PathVariable Long idClient) {
        return reservationService.findByClient(idClient);
    }

    @Operation(summary = "Lister les réservations d'un véhicule")
    @ApiResponse(responseCode = "200", description = "Réservations du véhicule")
    @GetMapping("/vehicule/{idVehicule}")
    public List<Reservation> findByVehicule(@Parameter(description = "Identifiant du véhicule") @PathVariable Long idVehicule) {
        return reservationService.findByVehicule(idVehicule);
    }

    @Operation(summary = "Créer une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Réservation créée"),
            @ApiResponse(responseCode = "400", description = "Données ou dates invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Reservation create(@RequestBody Reservation reservation) {
        return reservationService.create(reservation);
    }

    @Operation(summary = "Créer une réservation avec son contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Réservation et contrat créés"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping("/avec-contrat")
    @ResponseStatus(HttpStatus.CREATED)
    public Reservation createWithContrat(@RequestBody Reservation reservation) {
        if (reservation.getContrat() == null) {
            throw new IllegalArgumentException("Un contrat est requis pour cette opération.");
        }
        return reservationService.addReservationWithContrat(reservation, reservation.getContrat());
    }

    @Operation(summary = "Modifier une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Réservation modifiée"),
            @ApiResponse(responseCode = "400", description = "Données ou dates invalides"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    })
    @PutMapping("/{id}")
    public Reservation update(
            @Parameter(description = "Identifiant de la réservation") @PathVariable Long id,
            @RequestBody Reservation reservation) {
        return reservationService.update(id, reservation);
    }

    @Operation(summary = "Supprimer une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Réservation supprimée"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant de la réservation") @PathVariable Long id) {
        reservationService.deleteById(id);
    }
}
