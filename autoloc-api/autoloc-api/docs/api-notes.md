# Notes API REST, Postman et Swagger — AutoLoc (Atelier 5)

## A. Endpoints exposés (`server.servlet.context-path=/api`)

| Contrôleur | Verbe et route | Service appelé | Code succès | Codes d'erreur |
| :--- | :--- | :--- | :--- | :--- |
| `AgenceController` | `GET /api/agences` | `IAgenceService.findAll()` | `200` | — |
| `AgenceController` | `GET /api/agences/{id}` | `IAgenceService.findById(id)` | `200` | `404` |
| `AgenceController` | `POST /api/agences` | `IAgenceService.create(agence)` | `201` | `400` |
| `AgenceController` | `PUT /api/agences/{id}` | `IAgenceService.update(id, agence)` | `200` | `400`, `404` |
| `AgenceController` | `DELETE /api/agences/{id}` | `IAgenceService.deleteById(id)` | `204` | `404` |
| `AgenceController` | `PUT /api/agences/{idAgence}/affecter-employe/{idEmploye}` | `IAgenceService.affecterEmployeAAgence(...)` | `200` | `404` |
| `EmployeController` | `GET /api/employes` | `IEmployeService.findAll()` | `200` | — |
| `EmployeController` | `GET /api/employes/{id}` | `IEmployeService.findById(id)` | `200` | `404` |
| `EmployeController` | `POST /api/employes` | `IEmployeService.create(employe)` | `201` | `400` |
| `EmployeController` | `PUT /api/employes/{id}` | `IEmployeService.update(id, employe)` | `200` | `400`, `404` |
| `EmployeController` | `DELETE /api/employes/{id}` | `IEmployeService.deleteById(id)` | `204` | `404` |
| `VehiculeController` | `GET /api/vehicules` | `IVehiculeService.findAll()` | `200` | — |
| `VehiculeController` | `GET /api/vehicules/{id}` | `IVehiculeService.findById(id)` | `200` | `404` |
| `VehiculeController` | `GET /api/vehicules/statut/{statut}` | `IVehiculeService.findByStatut(statut)` | `200` | — |
| `VehiculeController` | `POST /api/vehicules` | `IVehiculeService.create(vehicule)` | `201` | `400` |
| `VehiculeController` | `PUT /api/vehicules/{id}` | `IVehiculeService.update(id, vehicule)` | `200` | `400`, `404` |
| `VehiculeController` | `DELETE /api/vehicules/{id}` | `IVehiculeService.deleteById(id)` | `204` | `404` |
| `VehiculeController` | `PUT /api/vehicules/{idVehicule}/affecter-equipement/{idEquipement}` | `IVehiculeService.affecterEquipementAVehicule(...)` | `200` | `404` |
| `VehiculeController` | `PUT /api/vehicules/{idVehicule}/desaffecter-equipement/{idEquipement}` | `IVehiculeService.desaffecterEquipementDeVehicule(...)` | `200` | `404` |
| `EquipementController` | `GET /api/equipements` | `IEquipementService.findAll()` | `200` | — |
| `EquipementController` | `GET /api/equipements/{id}` | `IEquipementService.findById(id)` | `200` | `404` |
| `EquipementController` | `POST /api/equipements` | `IEquipementService.create(equipement)` | `201` | `400` |
| `EquipementController` | `PUT /api/equipements/{id}` | `IEquipementService.update(id, equipement)` | `200` | `400`, `404` |
| `EquipementController` | `DELETE /api/equipements/{id}` | `IEquipementService.deleteById(id)` | `204` | `404` |
| `ClientController` | `GET /api/clients` | `IClientService.findAll()` | `200` | — |
| `ClientController` | `GET /api/clients/{id}` | `IClientService.findById(id)` | `200` | `404` |
| `ClientController` | `POST /api/clients` | `IClientService.create(client)` | `201` | `400` |
| `ClientController` | `POST /api/clients/batch` | `IClientService.createAll(clients)` | `201` | `400` |
| `ClientController` | `PUT /api/clients/{id}` | `IClientService.update(id, client)` | `200` | `400`, `404` |
| `ClientController` | `DELETE /api/clients/{id}` | `IClientService.deleteById(id)` | `204` | `404` |
| `ReservationController` | `GET /api/reservations` | `IReservationService.findAll()` | `200` | — |
| `ReservationController` | `GET /api/reservations/{id}` | `IReservationService.findById(id)` | `200` | `404` |
| `ReservationController` | `GET /api/reservations/client/{idClient}` | `IReservationService.findByClient(idClient)` | `200` | — |
| `ReservationController` | `GET /api/reservations/vehicule/{idVehicule}` | `IReservationService.findByVehicule(idVehicule)` | `200` | — |
| `ReservationController` | `POST /api/reservations` | `IReservationService.create(reservation)` | `201` | `400` |
| `ReservationController` | `POST /api/reservations/avec-contrat` | `IReservationService.addReservationWithContrat(...)` | `201` | `400` |
| `ReservationController` | `PUT /api/reservations/{id}` | `IReservationService.update(id, reservation)` | `200` | `400`, `404` |
| `ReservationController` | `DELETE /api/reservations/{id}` | `IReservationService.deleteById(id)` | `204` | `404` |
| `ContratController` | `GET /api/contrats` | `IContratService.findAll()` | `200` | — |
| `ContratController` | `GET /api/contrats/{id}` | `IContratService.findById(id)` | `200` | `404` |
| `ContratController` | `POST /api/contrats` | `IContratService.create(contrat)` | `201` | `400` |
| `ContratController` | `PUT /api/contrats/{id}` | `IContratService.update(id, contrat)` | `200` | `400`, `404` |
| `ContratController` | `DELETE /api/contrats/{id}` | `IContratService.deleteById(id)` | `204` | `404` |
| `ContratController` | `POST /api/contrats/{idContrat}/paiements` | `IContratService.addPaiementToContrat(...)` | `201` | `400`, `404` |
| `PaiementController` | `GET /api/paiements` | `IPaiementService.findAll()` | `200` | — |
| `PaiementController` | `GET /api/paiements/{id}` | `IPaiementService.findById(id)` | `200` | `404` |
| `PaiementController` | `POST /api/paiements` *(non exposé)* | — | — | `405` |
| `MaintenanceController` | `GET /api/maintenances` | `IMaintenanceService.findAll()` | `200` | — |
| `MaintenanceController` | `GET /api/maintenances/{id}` | `IMaintenanceService.findById(id)` | `200` | `404` |
| `MaintenanceController` | `POST /api/maintenances` | `IMaintenanceService.create(maintenance)` | `201` | `400` |
| `MaintenanceController` | `PUT /api/maintenances/{id}` | `IMaintenanceService.update(id, maintenance)` | `200` | `400`, `404` |
| `MaintenanceController` | `DELETE /api/maintenances/{id}` | `IMaintenanceService.deleteById(id)` | `204` | `404` |

---

## B. Annotations Jackson

| Association | Annotation retenue | Justification |
| :--- | :--- | :--- |
| `Contrat` ↔ `Paiement` | `@JsonManagedReference("contrat-paiements")` sur `Contrat.paiements` et `@JsonBackReference("contrat-paiements")` sur `Paiement.contrat` | Relation de composition (`cascade = ALL`) : permet de créer les paiements imbriqués dans le JSON d'un `POST /api/contrats`, tout en évitant la boucle infinie `Contrat -> Paiement -> Contrat` à la sérialisation. |
| `Agence` ↔ `Employe` / `Vehicule` | `@JsonIgnore` sur `Agence.employes` et `Agence.vehicules` | Les enfants (`Employe`, `Vehicule`) sont créés indépendamment en passant `{"agence": {"idAgence": 1}}`. Ignorer les listes côté inverse coupe la récursion sans bloquer la désérialisation côté propriétaire. |
| `Client` ↔ `Reservation` | `@JsonIgnore` sur `Client.reservations` | Coupe la boucle infinie tout en laissant `Reservation.client` désérialisable lors d'un `POST /api/reservations`. |
| `Vehicule` ↔ `Reservation` / `Maintenance` / `Equipement` | `@JsonIgnore` sur `Vehicule.reservations`, `Vehicule.maintenances` et `Equipement.vehicules` | Coupe les boucles bidirectionnelles côté inverse. |
| `Reservation` ↔ `Contrat` | `@JsonIgnore` sur `Reservation.contrat` | Coupe la boucle bidirectionnelle `OneToOne` tout en permettant à `Contrat` de recevoir `{"reservation": {"idReservation": 1}}`. |
| Proxys LAZY (`Agence`, `Client`, `Vehicule`, `Reservation`, `Contrat`) | `@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})` + `spring.jackson.serialization.fail-on-empty-beans=false` | Empêche Jackson d'échouer sur les proxys Hibernate (`ByteBuddyInterceptor`) en attendant l'introduction des DTO au Chapitre 10. |

**Différence entre `@JsonBackReference` et `@JsonIgnore`** :
- **`@JsonBackReference`** fonctionne en paire avec `@JsonManagedReference` : lors de la désérialisation JSON du parent (`Contrat`), Jackson réinjecte automatiquement la référence du parent dans chaque enfant (`paiement.setContrat(contrat)`). À la sérialisation, l'attribut annoté `@JsonBackReference` est omis pour éviter la boucle.
- **`@JsonIgnore`** ignore complètement l'attribut à la fois en sérialisation **et** en désérialisation. Il ne faut donc pas le placer sur `Reservation.client` ou `Contrat.reservation` (côté propriétaire), sinon le JSON envoyé en `POST` perdrait le lien.

---

## C. Postman et Swagger

- **Postman** sert à **tester et automatiser** les scénarios HTTP : on sauvegarde des requêtes rejouables par dossier (`Agences`, `Contrats`, `Paiements`...), des variables d'environnement (`{{baseUrl}}`, `{{contratId}}`), et des assertions JavaScript (`pm.test("Statut 201", ...)`). Exemple concret : enchaîner `POST /api/contrats` (qui mémorise `contratId`), `PUT /api/contrats/{{contratId}}`, `DELETE /api/contrats/{{contratId}}`, puis vérifier `GET /api/paiements` (`[]`) pour prouver la cascade `REMOVE`.
- **Swagger UI / SpringDoc OpenAPI** sert à **documenter et explorer** le contrat de l'API directement synchronisé avec le code (`/api/v3/api-docs` et `/api/swagger-ui.html`). Exemple concret : la section *Schemas* génère automatiquement la structure attendue de `Contrat` et `Paiement`, et les annotations `@Tag`, `@Operation`, `@ApiResponse` affichent clairement les codes `200`, `201`, `204`, `400` et `404` pour chaque endpoint.

---

## D. Anomalies SonarQube for IDE (SonarLint) et corrections

| Anomalie SonarQube for IDE | Règle / explication | Correction apportée |
| :--- | :--- | :--- |
| Injection de dépendance par attribut (`@Autowired private IContratService service;`) | **`java:S6813`** — L'injection par champ empêche l'immuabilité (`final`) et rend le contrôleur difficile à tester hors conteneur. | Injection systématique par constructeur via `@RequiredArgsConstructor` et champ `private final I...Service` dans les 9 contrôleurs de `web.controller`. |
| Exposition directe des entités JPA dans les endpoints `@RequestBody` / retour | **`java:S4684`** — Les entités persistantes exposées directement dans une API web couplent le schéma de base au contrat REST et exposent les champs internes. | Constaté comme limitation provisoire de l'Atelier 5 (documentée ; sera remplacée par des DTO dédiés au Chapitre 10 / Atelier 6). |
| Contrôleurs placés dans un ancien package `controllers` avec imports et méthodes obsolètes | **`java:S1128` / Organisation en couches** — Package non conforme à la structure cible et méthodes utilisant encore d'anciennes signatures. | Regroupement de tous les contrôleurs, `GlobalExceptionHandler` et `OpenApiConfig` dans `tn.esprit.autoloc.web.controller`, suppression de l'ancien package `controllers` et des imports inutiles. |

---

## E. Questions de compréhension

1. **Quel composant reçoit toutes les requêtes, et comment retrouve-t-il la méthode du contrôleur à appeler ?**  
   C'est le **`DispatcherServlet`** (point d'entrée unique de Spring MVC). Il consulte le **`HandlerMapping`**, qui associe le verbe HTTP (`GET`, `POST`, etc.) et l'URL de la requête à la méthode annotée correspondante dans les `@RestController`.

2. **Pourquoi `ContratController` dépend-il de `IContratService` et non de `ContratRepository` ni de `ContratServiceImpl` ?**  
   Il ne dépend pas de `IContratRepository` pour respecter la séparation en couches (un contrôleur reste mince, sans logique métier ni accès direct aux données). Il dépend de l'interface `IContratService` (et non de `ContratServiceImpl`) pour respecter l'inversion de dépendance (faible couplage, proxys AOP/Spring, testabilité).

3. **Pourquoi un `POST` renvoie-t-il `201` et un `DELETE` `204` ? Pourquoi une ressource absente donne-t-elle `404` et non `500` ?**  
   - `201 Created` indique qu'une nouvelle ressource a été créée avec succès côté serveur.  
   - `204 No Content` indique que la suppression a réussi et qu'il n'y a pas de corps de réponse à renvoyer.  
   - Une ressource introuvable est une erreur client (identifiant demandé inexistant) traduite par `GlobalExceptionHandler` en **`404 Not Found`**, alors que `500` est réservé aux pannes techniques internes inattendues du serveur.

4. **Pourquoi `PaiementController` n'expose-t-il que des `GET` ? Quelle réponse reçoit un `POST /api/paiements` ?**  
   Parce que `Paiement` est en relation de composition avec `Contrat` (`cascade = ALL`, `orphanRemoval = true`) : les paiements sont créés, modifiés ou supprimés via le `Contrat`. Un `POST /api/paiements` reçoit **`405 Method Not Allowed`** car seule la méthode `GET` est mappée sur `/paiements`.

5. **Quels risques présente l'exposition directe des entités JPA ? Pourquoi `Contrat.paiements` utilise-t-il `@JsonManagedReference` alors que `Agence.vehicules` utilise `@JsonIgnore` ?**  
   - **Risques** : couplage fort entre la base de données et le contrat API, fuite de champs internes/sensibles, boucles de sérialisation bidirectionnelles et erreurs de proxys LAZY (résolus ensuite par les DTO).  
   - `Contrat.paiements` utilise `@JsonManagedReference` car on veut pouvoir créer et retourner les paiements imbriqués dans le JSON du contrat (composition). À l'inverse, `Agence.vehicules` utilise `@JsonIgnore` car un véhicule est créé séparément en passant seulement `{"agence": {"idAgence": 1}}`, et on ne veut pas sérialiser toute la flotte dans chaque réponse d'agence.
