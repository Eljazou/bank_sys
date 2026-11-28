# bank_sys : microservice de gestion de comptes bancaires

`bank_sys` est un microservice Spring Boot qui permet de **créer et consulter des comptes bancaires**.
Les mêmes données sont exposées de deux façons : une **API REST** (documentée avec Swagger) et une **API GraphQL**
(testable avec GraphiQL). Les données sont stockées dans une base **H2 en mémoire**.

## Fonctionnalités

- **Gestion des comptes** : création d'un compte, liste de tous les comptes, consultation d'un compte par son id.
- **Numéro de compte généré automatiquement** (UUID) et date de création ajoutée lors de l'enregistrement.
- **Règle métier** : un compte ne peut pas être créé avec un solde négatif (erreur `400 Bad Request`).
- **Deux types de comptes** : `CURRENT_ACCOUNT` (compte courant) et `SAVING_ACCOUNT` (compte épargne).
- **API REST** via un contrôleur dédié (`CompteRestController`) qui renvoie des DTO.
- **Spring Data REST** : exposition automatique du repository, avec une projection `compteResume`.
- **API GraphQL** : queries `comptes` et `compteById`, mutation `createCompte`.
- **Documentation interactive** avec Swagger UI (springdoc-openapi).
- **Console H2** pour voir directement le contenu de la base.
- **Données de départ** : un compte d'exemple est créé au démarrage (`CommandLineRunner`).

## Captures d'écran

### Swagger UI : documentation de l'API REST
![Swagger UI](docs/screenshots/swagger-ui.png)

### GraphiQL : requête `comptes` sur l'API GraphQL
![GraphiQL](docs/screenshots/graphiql.png)

### Console H2 : contenu de la table `COMPTE`
![Console H2](docs/screenshots/h2-console.png)

## Stack technique

| Élément | Technologie |
|---|---|
| Langage | Java 17 |
| Framework | Spring Boot 4.1.1 |
| Build | Maven (wrapper `mvnw` inclus) |
| Persistance | Spring Data JPA + Hibernate |
| Base de données | H2 (en mémoire) |
| API REST | Spring Web MVC + Spring Data REST |
| API GraphQL | Spring for GraphQL (`spring-boot-starter-graphql`) |
| Documentation | springdoc-openapi (Swagger UI) |
| Utilitaires | Lombok |

## Lancer le projet

**Prérequis** : Java 17 installé (Maven n'est pas nécessaire, le wrapper `mvnw` est fourni).

```bash
# Windows
.\mvnw spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

L'application démarre sur le port **8081**. Adresses utiles :

| Outil | URL |
|---|---|
| API REST | http://localhost:8081/comptes |
| Swagger UI | http://localhost:8081/swagger-ui/index.html |
| GraphQL (endpoint) | `POST` http://localhost:8081/graphql |
| GraphiQL | http://localhost:8081/graphiql |
| Console H2 | http://localhost:8081/h2-console (JDBC URL : `jdbc:h2:mem:bank_db`, utilisateur `sa`, sans mot de passe) |

## Utilisation de l'API

### REST

| Méthode | URL | Description |
|---|---|---|
| `GET` | `/comptes` | Liste de tous les comptes |
| `GET` | `/comptes/{id}` | Un compte par son id (`404` si introuvable) |
| `POST` | `/comptes` | Création d'un compte |

Exemple de création :

```bash
curl -X POST http://localhost:8081/comptes \
  -H "Content-Type: application/json" \
  -d '{"prenom":"Sara","nom":"Bennani","email":"sara.bennani@example.com","solde":2500,"type":"SAVING_ACCOUNT"}'
```

Réponse :

```json
{
  "numeroCompte": "58669ab7-16d4-4997-ab66-3aafe7f4caab",
  "prenom": "Sara",
  "nom": "Bennani",
  "email": "sara.bennani@example.com",
  "solde": 2500.0,
  "type": "SAVING_ACCOUNT"
}
```

### GraphQL

Le schéma se trouve dans `src/main/resources/graphql/schema.graphqls`.

```graphql
# Liste des comptes
query {
  comptes { numeroCompte prenom nom solde type }
}

# Un compte par son id
query {
  compteById(id: 1) { numeroCompte nom solde }
}

# Création d'un compte
mutation {
  createCompte(compte: {
    prenom: "Sara", nom: "Bennani", email: "sara.bennani@example.com",
    solde: 2500, type: SAVING_ACCOUNT
  }) { numeroCompte solde type }
}
```

## Architecture

Les contrôleurs (REST et GraphQL) passent toujours par le service, jamais directement par le repository :

```
Client ──► CompteRestController (REST) ─┐
                                        ├──► CompteService ──► CompteRepository ──► H2
Client ──► CompteGraphQLController ─────┘         │
                                            CompteMapper (Entité ⇄ DTO)
```

## Structure du projet

```
src/main/java/com/example/bank_sys/
├── BankSysApplication.java        # Point d'entrée + compte d'exemple au démarrage
├── config/RestConfig.java         # Configuration de Spring Data REST (projection)
├── dto/CompteDTO.java             # Objet renvoyé au client (sans id ni createdAt)
├── entity/Compte.java             # Entité JPA (table COMPTE)
├── enums/AccountType.java         # CURRENT_ACCOUNT, SAVING_ACCOUNT
├── graphql/CompteGraphQLController.java  # Queries et mutation GraphQL
├── mapper/CompteMapper.java       # Conversion Entité ⇄ DTO
├── projection/CompteProjection.java      # Projection "compteResume" (Spring Data REST)
├── repository/CompteRepository.java      # Repository JPA exposé sur /comptes
├── service/CompteService.java     # Interface du service
├── service/CompteServiceImpl.java # Logique métier
└── web/CompteRestController.java  # Endpoints REST
src/main/resources/
├── application.properties         # Port 8081, H2, GraphiQL
└── graphql/schema.graphqls        # Schéma GraphQL
```

## Auteur

Abdessamad El Jazouly
