package tn.esprit.autoloc.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.service.IService_Client;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IService_Client clientService;

    // GET /api/clients — Récupérer tous les clients
    @GetMapping
    public ResponseEntity<List<Client>> getAllClients() {
        return ResponseEntity.ok(clientService.retrieveAllClients());
    }

    // GET /api/clients/{id} — Récupérer un client par ID
    @GetMapping("/{id}")
    public ResponseEntity<Client> getClientById(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.retrieveClient(id));
    }

    // POST /api/clients — Ajouter un client
    @PostMapping
    public ResponseEntity<Client> addClient(@RequestBody Client client) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.addClient(client));
    }

    // POST /api/clients/batch — Ajouter plusieurs clients
    @PostMapping("/batch")
    public ResponseEntity<List<Client>> addClients(@RequestBody List<Client> clients) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.addClients(clients));
    }

    // PUT /api/clients — Modifier un client
    @PutMapping
    public ResponseEntity<Client> updateClient(@RequestBody Client client) {
        return ResponseEntity.ok(clientService.updateClient(client));
    }

    // DELETE /api/clients/{id} — Supprimer un client
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        clientService.removeClient(id);
        return ResponseEntity.noContent().build();
    }
}
