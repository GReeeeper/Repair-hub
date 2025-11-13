# RepairHub – Gestion d'un Magasin de Réparation d'Appareils Électroniques

## À propos

RepairHub est une application desktop Java conçue pour digitaliser la gestion d'un atelier de réparation d'appareils électroniques (téléphones, ordinateurs, périphériques, etc.). Elle centralise le suivi des demandes, la relation client, la gestion des stocks d'articles liés aux réparations et la comptabilité, tout en garantissant la confidentialité des données entre réparateurs.

## Fonctionnalités clés

- **Gestion multi-profils** : comptes distincts pour le propriétaire et chaque réparateur, avec onglets privés.
- **Suivi des réparations** : création d'une demande incluant client, articles et état d'avancement, avec code de suivi client.
- **Pilotage financier** : caisses globale et individuelles, calcul automatique des commissions mensuelles.
- **Notifications internes** : changement d'état (réparé, à collecter, payé) relayé au client et au propriétaire.
- **Architecture MVC** : séparation claire entre modèles, vues Swing/JavaFX (selon implémentation) et contrôleurs.

## Structure du projet

- `src/com/repairshop/model` : entités métier (`Client`, `DemandeReparation`, `Reparateur`, etc.).
- `src/com/repairshop/controller` : logique applicative (`ReparationController`).
- `src/com/repairshop/dao` : accès aux données (`ReparationDAO`, `DatabaseConnection`).
- `src/com/repairshop/view` : interfaces desktop pour le propriétaire et les réparateurs.
- `src/com/repairshop/utils` : constantes et utilitaires partagés.

## Démarrage rapide

1. **Pré-requis**
   - JDK 17 ou supérieur
   - Driver JDBC compatible avec la base choisie (SQLite ou MySQL recommandé)

2. **Configuration**
   - Ajuster les paramètres de connexion dans `DatabaseConnection`.
   - Préparer la base de données avec les tables `utilisateurs`, `demandes`, `articles`, `transactions`.

3. **Lancement**
   - Compiler via `javac` ou votre IDE (Eclipse, IntelliJ).
   - Exécuter la classe principale du module interface (`MainLoginFrame`).

## Roadmap suggérée

- Intégration d'une capture photo depuis caméra CCTV au moment de l'enregistrement d'une demande.
- Ajout d'un module de reporting (chiffre d'affaires, taux de satisfaction).
- Support multilingue (FR/EN) de l'interface.
- Déploiement via installateur desktop (MSI/DMG).

## Contribution

Les contributions sont les bienvenues : proposez des améliorations, corrigez des bugs ou suggérez de nouvelles fonctionnalités via issues et pull requests.

---

© 2025 Toumi Mehdi (GReeeeper) & équipe – Projet académique de gestion d'atelier de réparation.

