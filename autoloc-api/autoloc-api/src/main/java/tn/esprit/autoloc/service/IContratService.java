package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;

import java.util.List;

public interface IContratService {
    List<Contrat> retrieveAllContrats();
    Contrat addContrat(Contrat c);
    Contrat updateContrat(Contrat c);
    Contrat retrieveContrat(Long id);
    void removeContrat(Long id);
    // Atelier 2 : ajouter un paiement à un contrat (cascade OneToMany)
    Paiement addPaiementToContrat(Long idContrat, Paiement p);
}
