# Notes sur la couche Service, IoC et Injection de Dépendances — AutoLoc (Atelier 4)

## A. Modes d'injection comparés

| Critère | Injection par Constructeur (`@RequiredArgsConstructor` + `final`) | Injection par Attribut (`@Autowired private ...`) |
| :--- | :--- | :--- |
| Champ `final` possible ? | **Oui** : garantit l'immuabilité de la dépendance après construction. | **Non** : le champ ne peut pas être `final` car l'injection a lieu après l'instanciation. |
| Dépendance visible dans la signature de la classe ? | **Oui** : le constructeur expose explicitement toutes les dépendances obligatoires. | **Non** : les dépendances sont cachées en champs privés. |
| Classe utilisable avec `new` hors conteneur sans dépendance `null` ? | **Oui** : impossible d'instancier le service sans lui fournir ses dépendances (ex. mocks en test unitaire). | **Non** : `new ContratServiceImpl()` laisse les champs à `null` (risque de `NullPointerException`). |
| Signalé par SonarQube for IDE ? | **Non** (pratique recommandée). | **Oui** : déclenche la règle **`java:S6813`** (*Remove this field injection and use constructor injection instead*). |

---

## B. Couche Service (9 services)

| Service | Dépendances injectées | Mode | Justification |
| :--- | :--- | :--- | :--- |
| `ContratServiceImpl` | `IContratRepository` | Constructeur | Gère le CRUD du contrat, refuse `idContrat` non null à la création et un `montantTotal` négatif, garantit `ResourceNotFoundException` si absent, et gère l'ajout de paiements par cascade. |
| `AgenceServiceImpl` | `IAgenceRepository`, `IEmployeRepository` | Constructeur | Gère le CRUD d'une agence en validant les attributs obligatoires (`nom`, `ville`, `adresse`) et permet l'affectation d'un employé à une agence. |
| `EmployeServiceImpl` | `IEmployeRepository` | Constructeur | Gère le CRUD des employés, vérifie que `nom`, `prenom` et `role` sont renseignés, et recharge l'existant avant modification. |
| `VehiculeServiceImpl` | `IVehiculeRepository`, `IEquipementRepository` | Constructeur | Gère le CRUD des véhicules, refuse une immatriculation vide ou un `tarifJournalier` négatif, et gère l'association `@ManyToMany` avec les équipements. |
| `EquipementServiceImpl` | `IEquipementRepository` | Constructeur | Gère le CRUD des équipements partagés et refuse un `libelle` vide ou blanc. |
| `ClientServiceImpl` | `IClientRepository` | Constructeur | Gère le CRUD des clients en validant les informations d'identification obligatoires (`nom`, `prenom`, `email`, `numPermis`). |
| `ReservationServiceImpl` | `IReservationRepository` | Constructeur | Gère le CRUD des réservations, refuse une `dateFin` antérieure à la `dateDebut`, et supporte la création en cascade avec `Contrat`. |
| `PaiementServiceImpl` | `IPaiementRepository` | Constructeur | Service en lecture seule (`findById`, `findAll` uniquement) : la création, modification et suppression des paiements passent par le parent `Contrat`. |
| `MaintenanceServiceImpl` | `IMaintenanceRepository` | Constructeur | Gère le CRUD des maintenances et vérifie que `dateFin` n'est pas antérieure à `dateDebut`. |

---

## C. Diagnostic des messages d'erreur du conteneur Spring IoC

### Message 1 — `ContratController` ne trouve pas `IContratService`
- **Exception** : `NoSuchBeanDefinitionException` (souvent enveloppée dans `UnsatisfiedDependencyException`).
- **Bean concerné** : `ContratController` (paramètre 0 du constructeur demandant `IContratService`).
- **Deux causes probables côté `ContratServiceImpl`** :
  1. Annotation `@Service` (ou `@Component`) oubliée sur la classe `ContratServiceImpl`.
  2. Classe `ContratServiceImpl` placée en dehors du package racine scanné (`tn.esprit.autoloc`).
- **Correction** : Ajouter `@Service` sur `ContratServiceImpl` et vérifier qu'elle se trouve bien dans `tn.esprit.autoloc.service`.

### Message 2 — `NotificationController` trouve 2 beans (`emailNotificateur`, `smsNotificateur`)
- **Exception** : `NoUniqueBeanDefinitionException` (enveloppée dans `UnsatisfiedDependencyException`).
- **Bean concerné** : `NotificationController` (paramètre 0 du constructeur).
- **Cause** : Deux implémentations de la même interface sont enregistrées comme beans dans le contexte Spring, créant une ambiguïté.
- **Deux corrections possibles** :
  1. **`@Primary` sur la classe** : poser `@Primary` sur l'une des classes d'implémentation (ex. `EmailNotificateur`) pour la désigner comme bean par défaut.
  2. **`@Qualifier` sur le paramètre du constructeur** : poser `@Qualifier("emailNotificateur")` (ou `"smsNotificateur"`) directement devant le paramètre dans le constructeur de `NotificationController` pour choisir explicitement le bean à injecter.

### Message 3 — Dépendance circulaire (`clientServiceImpl` ↔ `reservationServiceImpl`)
- **Exception** : `BeanCurrentlyInCreationException` (enveloppée dans `UnsatisfiedDependencyException`).
- **Beans concernés** : `clientServiceImpl` et `reservationServiceImpl`.
- **Pourquoi l'injection par constructeur rend le cycle impossible à contourner** : pour instancier `ClientServiceImpl`, Spring doit d'abord passer une instance complète de `IReservationService` au constructeur, qui lui-même exige d'abord une instance complète de `IClientService` (interblocage à l'étape d'instanciation).
- **Piste de conception pour supprimer le cycle** :
  - Injecter directement le repository nécessaire (ex. `IReservationRepository` dans `ClientServiceImpl` ou `IClientRepository` dans `ReservationServiceImpl`) au lieu d'injecter un autre service ;
  - Ou extraire la responsabilité partagée dans un troisième service dédié (ou un composant transverse).

---

## D. Anomalies SonarQube for IDE (SonarLint) et corrections

| Anomalie SonarQube for IDE | Règle / explication | Correction apportée |
| :--- | :--- | :--- |
| Injection par attribut (`@Autowired private IContratRepository contratRepository;`) | **`java:S6813`** — L'injection par champ empêche l'utilisation de `final`, cache les dépendances et complique les tests hors conteneur. | Utilisation systématique de l'injection par constructeur via `@RequiredArgsConstructor` et champs `private final` sur les 9 `...ServiceImpl`. |
| Lever une exception générique (`throw new RuntimeException(...)`) | **`java:S112`** — Lever des exceptions trop génériques (`RuntimeException`, `Exception`) nuit à la clarté de l'API et empêche un traitement ciblé des erreurs. | Création et utilisation de l'exception métier dédiée `ResourceNotFoundException` (dans `tn.esprit.autoloc.exception`) dans tous les `findById` et `deleteById`. |
| Noms de classes de service non conformes (`AgenceService`, `ClientService` au lieu de `...ServiceImpl`) | **`java:S101` / Convention AutoLoc** — Les implémentations de service doivent respecter la convention `I...Service` / `...ServiceImpl` et le nommage PascalCase. | Renommage de toutes les implémentations selon la convention `...ServiceImpl` (`AgenceServiceImpl`, `ClientServiceImpl`, etc.). |
| Duplication des chaînes de nom de ressource / code mort dans les services | **`java:S1192` / `java:S1128`** — Éviter les littéraux répétés et imports/champs inutilisés. | Extraction de constantes `private static final String RESOURCE_...` et validation factorisée dans des méthodes privées `validate...()` propres à chaque service. |

---

## E. Questions de compréhension

1. **Où est le `new` de `ContratServiceImpl` et qui l'exécute ?**
   Il n'y a pas de `new ContratServiceImpl(...)` écrit dans notre code : c'est le conteneur Spring IoC (`ApplicationContext`, démarré par `SpringApplication.run(...)`) qui instancie `ContratServiceImpl` via réflexion en appelant le constructeur généré par Lombok, après avoir résolu et créé le proxy `IContratRepository`.

2. **Pourquoi un contrôleur dépendra-t-il de `IContratService` et non de `ContratServiceImpl` ?**
   Pour respecter le principe d'inversion de dépendance (faible couplage) : le contrôleur dépend d'une abstraction (l'interface), ce qui permet de changer d'implémentation, d'appliquer des proxys Spring (ex. `@Transactional`, AOP) ou de fournir un mock en test sans modifier le contrôleur.

3. **Pourquoi un service singleton doit-il rester sans état ? Donner un exemple de bug.**
   Par défaut (`singleton`), une seule instance du service est partagée simultanément par tous les threads/requêtes HTTP. S'il possédait un attribut modifiable (ex. `private Contrat contratCourant;`), la requête d'un client A pourrait écraser ou lire le `contratCourant` d'un client B en plein traitement (condition de course / fuite de données).

4. **Pourquoi `update` charge-t-il l'entité existante avant d'appeler `save` au lieu de lui passer directement l'objet reçu ?**
   Passer directement l'objet reçu à `save()` déclencherait un `merge` qui écraserait en base les colonnes non renseignées (mises à `null`) et risquerait de vider les collections associées (comme `paiements` avec `orphanRemoval = true`, provoquant des suppressions involontaires). Charger l'existant permet de vérifier son existence et de ne recopier que les attributs autorisés.

5. **Quelle différence entre `@Component` et `@Bean` ? Entre `@Primary` et `@Qualifier` ? Pourquoi `IPaiementService` n'expose-t-il ni création, ni modification, ni suppression ?**
   - **`@Component` vs `@Bean`** : `@Component` (et ses stéréotypes `@Service`, `@Repository`, `@Controller`) s'applique sur une classe du projet détectée automatiquement par le scan ; `@Bean` s'applique sur une méthode dans une classe `@Configuration` pour déclarer explicitement un bean (ex. classe d'une bibliothèque externe ou construction personnalisée).
   - **`@Primary` vs `@Qualifier`** : `@Primary` se place sur la classe d'un bean pour le définir comme choix par défaut en cas d'ambiguïté ; `@Qualifier("nomBean")` se place au point d'injection pour sélectionner explicitement un bean précis.
   - **`IPaiementService` en lecture seule** : `Paiement` est dans une relation de composition avec `Contrat` (`CascadeType.ALL` + `orphanRemoval = true`). Un paiement n'a pas d'existence métier autonome : toute création, mise à jour ou suppression doit passer par `Contrat` pour préserver l'intégrité du cycle de vie.
