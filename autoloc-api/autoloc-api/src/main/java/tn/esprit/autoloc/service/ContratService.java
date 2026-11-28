package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.repository.ContratRepository;
import tn.esprit.autoloc.repository.PaiementRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratService implements IContratService {

    private final ContratRepository contratRepository;
    private final PaiementRepository paiementRepository;

    @Override
    public List<Contrat> retrieveAllContrats() {
        return contratRepository.findAll();
    }

    @Override
    public Contrat addContrat(Contrat c) {
        return contratRepository.save(c);
    }

    @Override
    public Contrat updateContrat(Contrat c) {
        return contratRepository.save(c);
    }

    @Override
    public Contrat retrieveContrat(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Contrat introuvable : " + id));
    }

    @Override
    public void removeContrat(Long id) {
        contratRepository.deleteById(id);
    }

    // Atelier 2 : Cascade OneToMany — ajouter un paiement à un contrat
    // La relation Contrat -> Paiements a CascadeType.ALL + orphanRemoval
    @Override
    public Paiement addPaiementToContrat(Long idContrat, Paiement p) {
        Contrat contrat = retrieveContrat(idContrat);
        p.setContrat(contrat);
        contrat.getPaiements().add(p);
        contratRepository.save(contrat); // cascade sauvegarde le paiement automatiquement
        return p;
    }
}
