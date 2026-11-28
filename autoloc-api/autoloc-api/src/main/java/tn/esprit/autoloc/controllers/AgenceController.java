package tn.esprit.autoloc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;

    @GetMapping
    public ResponseEntity<List<Agence>> getAllAgences() {
        return ResponseEntity.ok(agenceService.retrieveAllAgences());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Agence> getAgenceById(@PathVariable Long id) {
        return ResponseEntity.ok(agenceService.retrieveAgence(id));
    }

    @PostMapping
    public ResponseEntity<Agence> addAgence(@RequestBody Agence agence) {
        return ResponseEntity.status(HttpStatus.CREATED).body(agenceService.addAgence(agence));
    }

    @PutMapping
    public ResponseEntity<Agence> updateAgence(@RequestBody Agence agence) {
        return ResponseEntity.ok(agenceService.updateAgence(agence));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgence(@PathVariable Long id) {
        agenceService.removeAgence(id);
        return ResponseEntity.noContent().build();
    }

    // Atelier 2 : Affectation ManyToOne — affecter un employé à une agence
    @PutMapping("/{idAgence}/affecter-employe/{idEmploye}")
    public ResponseEntity<Employe> affecterEmploye(
            @PathVariable Long idAgence, @PathVariable Long idEmploye) {
        return ResponseEntity.ok(agenceService.affecterEmployeAAgence(idEmploye, idAgence));
    }
}
