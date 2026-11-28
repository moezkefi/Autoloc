# Stratégie de chargement (Fetch) et propagation (Cascade) — AutoLoc

Ce document justifie les choix de `FetchType`, `CascadeType` et `orphanRemoval` appliqués aux associations JPA du modèle AutoLoc (Atelier 2).

| Association | Fetch | Cascade | Justification |
| :--- | :--- | :--- | :--- |
| Contrat → Paiement | LAZY | ALL + orphanRemoval | Un paiement n'existe que rattaché à son contrat (composition) ; supprimer le contrat ou retirer un paiement de la collection doit supprimer le paiement en base. Le chargement `LAZY` évite de charger les paiements à chaque lecture de contrat. |
| Agence → Vehicule | LAZY | Aucune | Un véhicule survit à la suppression ou fermeture de son agence (il peut être réaffecté) ; aucune cascade ne doit être propagée. Le chargement `LAZY` évite de charger toute la flotte d'une agence inutilement. |
| Agence → Employe | LAZY | Aucune | Un employé est une entité autonome qui ne doit pas être supprimée automatiquement avec son agence. Le chargement `LAZY` évite de charger tous les employés lors de la lecture d'une agence. |
| Vehicule ↔ Equipement | LAZY | Aucune | Les équipements (GPS, siège bébé, etc.) sont partagés entre plusieurs véhicules ; supprimer un véhicule ne doit jamais supprimer les équipements. Utilisation d'un `Set` pour éviter les doublons et optimiser les opérations JPA sur `@ManyToMany`. |
| Client → Reservation | LAZY | PERSIST | Enregistrer un client avec de nouvelles réservations peut propager la persistance (`PERSIST`), mais supprimer un client ne doit pas effacer l'historique des réservations / facturation sans contrôle métier. Chargement `LAZY` sur la collection et sur le `@ManyToOne` côté `Reservation`. |
| Reservation → Vehicule | LAZY | Aucune | Une réservation référence un véhicule existant ; supprimer une réservation ne doit jamais supprimer le véhicule associé. `LAZY` est forcé sur `@ManyToOne` pour éviter le chargement en cascade du graphe d'objets. |
| Reservation ↔ Contrat | LAZY | ALL (côté Reservation) | Le contrat dépend directement de la réservation (cycle de vie lié en `OneToOne`) : la création/mise à jour/suppression d'une réservation se propage à son contrat. `LAZY` est forcé sur `@OneToOne` des deux côtés. |
| Vehicule → Maintenance | LAZY | PERSIST | La création d'un véhicule ou l'ajout de maintenances peut propager la persistance (`PERSIST`), tout en conservant un contrôle explicite pour la suppression. Chargement `LAZY` sur la collection et sur `@ManyToOne`. |
