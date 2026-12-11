# SpringStockMvc

## Présentation

Application web de gestion d'articles et de panier réalisée dans le cadre du module Spring de la formation CDA à la FMS Academy.

## Technologies utilisées

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA / Hibernate
- Thymeleaf
- Bootstrap
- MariaDB
- Lombok
- Maven

## Fonctionnalités réalisées

### Gestion des articles

- Affichage des articles avec pagination.
- Recherche par mot-clé.
- Création, modification et suppression d'un article.
- Validation des données saisies dans les formulaires.

### Gestion des catégories

- Association des articles à une catégorie.
- Filtrage des articles par catégorie.
- Combinaison de la recherche par mot-clé et du filtre par catégorie.
- Conservation des filtres lors de la pagination et de la suppression.

### Gestion du panier

- Ajout d'articles au panier.
- Consultation du panier depuis le menu de navigation.
- Augmentation et diminution des quantités.
- Suppression d'une ligne du panier.
- Calcul des sous-totaux et du montant total.
- Conservation du panier en session HTTP, sans authentification.

## Architecture du projet

Le projet est organisé en plusieurs packages :

- `entities` : entités JPA et classes de gestion du panier.
- `dao` : repositories permettant l'accès aux données.
- `service` : logique métier.
- `web` : contrôleurs Spring MVC.
- `templates` : vues Thymeleaf.
- `static` : ressources statiques.

## Installation et démarrage

### Prérequis

- Java 17
- MariaDB

### Configuration

Créer une base de données `stock` dans MariaDB.

Configurer la connexion dans le fichier `application.properties` :

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/stock
spring.datasource.username=spring_user
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
```

Le mot de passe doit être renseigné dans la variable d'environnement `DB_PASSWORD`.

### Lancement de l'application

Depuis la racine du projet :

```powershell
.\mvnw.cmd spring-boot:run
```

Accéder à l'application : http://localhost:8080/index

Le jeu de données de test est disponible dans le fichier `docs/jeu-essai.md`.

## État d'avancement

| Exercice | État |
|---|---|
| 1 — Gestion des articles | Terminé |
| 2 — Filtrage par catégorie | Terminé |
| 3 — Modification d'un article | Terminé |
| 4 — Gestion du panier | Partiellement terminé |
| Bonus | Non réalisé |

## Améliorations à prévoir

- Sélection d'une catégorie lors de la création ou de la modification d'un article.
- Amélioration de la gestion des exceptions.
- Conservation des filtres après modification ou ajout au panier.
- Passage de commande et enregistrement en base de données.
- Authentification et gestion des comptes utilisateurs.
- Refactorisation du code.