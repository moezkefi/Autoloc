package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.ClientRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class Service_Client implements IService_Client {

    private final ClientRepository clientRepo;

    @Override
    public List<Client> retrieveAllClients() {
        return clientRepo.findAll();
    }

    @Override
    public Client addClient(Client c) {
        return clientRepo.save(c);
    }

    @Override
    public Client updateClient(Client c) {
        return clientRepo.save(c);
    }

    @Override
    public Client retrieveClient(Long idClient) {
        return clientRepo.findById(idClient)
                .orElseThrow(() -> new IllegalArgumentException("Client introuvable : " + idClient));
    }

    @Override
    public void removeClient(Long idClient) {
        clientRepo.deleteById(idClient);
    }

    @Override
    public List<Client> addClients(List<Client> clients) {
        return clientRepo.saveAll(clients);
    }
}