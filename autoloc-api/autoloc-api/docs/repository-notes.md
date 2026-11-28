# Notes sur la couche Repository et Analyse Qualité — AutoLoc (Atelier 3)

## 1. Choix des interfaces Spring Data JPA

Toutes les interfaces du package `tn.esprit.autoloc.repository` suivent la convention `I...Repository` et étendent `JpaRepository<Entité, Long>`.

| Interface | Étend | Justification |
| :--- | :--- | :--- |
| `IContratRepository` | `JpaRepository<Contrat, Long>` | CRUD complet, `findAll()` renvoie une `List` (au lieu d'un `Iterable`), support du tri/pagination et de `saveAndFlush`. |
| `IPaiementRepository` | `JpaRepository<Paiement, Long>` | Lecture directe des paiements et requêtes par mode de paiement ou contrat (`findByModePaiement`, `findByContratIdContrat`). Règle métier : la création et la suppression passent par le parent `Contrat` (cascade + `orphanRemoval`). |
| `IAgenceRepository` | `JpaRepository<Agence, Long>` | CRUD complet avec retour `List`, pagination et recherche par ville (`findByVille`). |
| `IEmployeRepository` | `JpaRepository<Employe, Long>` | CRUD complet avec retour `List`, filtrage par rôle et par agence (`findByRole`, `findByAgenceIdAgence`). |
| `IVehiculeRepository` | `JpaRepository<Vehicule, Long>` | CRUD complet, tri/pagination sur la flotte, requêtes dérivées par statut et par agence (`findByStatut`, `findByAgenceIdAgence`). |
| `IEquipementRepository` | `JpaRepository<Equipement, Long>` | CRUD complet avec retour `List` et tri/pagination pour gérer le référentiel des équipements partagés. |
| `IClientRepository` | `JpaRepository<Client, Long>` | CRUD complet avec retour `List`, recherche par attributs uniques (`findByEmail`, `findByNumPermis`). |
| `IReservationRepository` | `JpaRepository<Reservation, Long>` | CRUD complet, tri/pagination, requêtes dérivées par statut, client et véhicule. |
| `IMaintenanceRepository` | `JpaRepository<Maintenance, Long>` | CRUD complet, suivi des maintenances par véhicule et maintenances en cours (`findByDateFinIsNull`). |

> **Note sur les suppressions en lot (`deleteAllInBatch`, `deleteAllByIdInBatch`)** : à éviter sur les entités avec composition (comme `Contrat`), car elles contournent le contexte de persistance Hibernate et désactivent `CascadeType.REMOVE` et `orphanRemoval`.

---

## 2. Anomalies relevées avec SonarQube for IDE (SonarLint) et corrections

| Anomalie SonarQube for IDE | Règle / explication | Correction apportée |
| :--- | :--- | :--- |
| Noms de classes/interfaces non conformes (`client_repo`, `IService_Client`, `Service_Client`) | **java:S101** — Les noms de classes et d'interfaces doivent respecter le format PascalCase sans underscores (`^[A-Z][a-zA-Z0-9]*$`), et la convention AutoLoc impose le préfixe `I...Repository`. | Suppression de `client_repo` et renommage des 9 repositories en `I...Repository` (`IClientRepository`, etc.), ainsi que `IClientService` / `ClientService`. |
| Champs privés injectés non utilisés dans les services (`clientRepository` et `vehiculeRepository` dans `ReservationService`, `paiementRepository` dans `ContratService`) | **java:S1068 / java:S1481** — Les champs privés inutilisés et leurs imports associés encombrent le code (code mort) et créent des dépendances inutiles dans le graphe Spring. | Suppression des champs et imports inutilisés dans `ReservationService` et `ContratService`. |
| Imports inutilisés et code placeholder mort dans `ReservationController` (`Contrat`, `Map`, appel `retrieveReservation(0L)`) | **java:S1128 / java:S1854** — Imports inutilisés et implémentation factice provoquant une erreur à l'exécution. | Nettoyage des imports inutilisés et implémentation réelle de l'endpoint `/api/reservations/avec-contrat` avec validation. |
| Utilisation de `List` au lieu de `Set` sur l'association `@ManyToMany` (`Vehicule` ↔ `Equipement`) | **Bonne pratique JPA / Hibernate** — Une `List` sur `@ManyToMany` oblige Hibernate à supprimer toutes les lignes de la table de jointure puis tout réinsérer lors d'une modification, et autorise les doublons en mémoire. | Remplacement par `Set<Equipement>` / `Set<Vehicule>` (`HashSet<>()`) dans `Vehicule` et `Equipement`. |
