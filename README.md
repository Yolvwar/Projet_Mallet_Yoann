# ProxiBanque

API Spring Boot de gestion des clients : création, consultation, modification et suppression.

## Lancement

Java 21 requis. Depuis la racine du projet :

```bash
./gradlew bootRun
```

Swagger : http://localhost:8080/swagger-ui.html

## Fonctionnement

- Créer un client crée et enregistre automatiquement un **compte courant** : numéro généré, date d'ouverture et solde à zéro. Le compte épargne n'est pas créé automatiquement seulement le compte courant.
- Supprimer un client supprime aussi ses comptes, uniquement si leurs soldes sont à zéro ( j'ai créer une exception pour vérifier ça).
- Si un compte a un solde **positif ou négatif**, `AccountNotEmptyException` bloque la suppression : **409 Conflict**, `Account balance must be zero before deletion`. Le client et ses comptes sont conservés.

## Pas pu faire

J'aurais voulu implémenter :

- le delete sur un account
- les transactions/virements entre comptes mais je n'ai pas eu le temps.

# IA utilisation

Cette documentation à été générer grâce a un agent IA , et il m'a également aidé à implémenter l'exception du solde à zéro pour la suppresion d'un compte et également pour pour AccountMapper et sa structure.

## UML

```mermaid
classDiagram
    direction LR

    class Agence {
        +String alpha_id
        +Date created_at
    }

    class Gerant {
        +Long id
        +String name
        +String firstname
    }

    class Client {
        +Long id
        +String name
        +String firstname
        +String address
        +String postal_code
        +String town
        +String phone
    }

    class Conseiller {
        +Long id
        +String name
        +String firstname
    }

    class Compte {
        +String accountNumber
        +Double balance
        +Date created_at
        +add(Double amount)
        +subtract(Double amount)
    }

    class CompteCourant {
        +Double overdraft_limit = 1000
    }

    class CompteEpargne {
        +Double interestRate = 0.03
    }

    Agence "1" -- "1" Gerant : dirigee par
    Agence "1" -- "0..*" Conseiller : contient
    Gerant "1" -- "0..*" Conseiller : responsable
    Conseiller "1" -- "0..10" Client : accompagne

    Compte <|-- CompteCourant
    Compte <|-- CompteEpargne

    Client "1" *-- "0..1" CompteCourant : possede
    Client "1" *-- "0..1" CompteEpargne : possede
```

## Routes

| Méthode | Route | Action | Statut si succès |
| --- | --- | --- | --- |
| POST | `/clients` | Créer | 200 |
| GET | `/clients` | Lister | 200 |
| GET | `/clients/{id}` | Consulter | 200 |
| PATCH | `/clients/{id}` | Modifier | 200 |
| DELETE | `/clients/{id}` | Supprimer | 204 |
| POST | `/clients/{clientId}/saving-account` | Créer un compte épargne sans corps JSON | 200 |
| GET | `/clients/{clientId}/accounts` | Lister les comptes du client | 200 |
| GET | `/accounts/{id}` | Consulter un compte | 200 |

Client ou compte introuvable : **404**. Champs obligatoires manquants ou vides à la création d'un client : **422**.
Suppression d'un client avec un compte à solde non nul : **409**.

## Exemples curl

Remplacer `1` par l'identifiant du client et `2` par l'identifiant du compte retourné par l'API.

```bash
# Créer un client et son compte courant
curl -X POST http://localhost:8080/clients \
  -H 'Content-Type: application/json' \
  -d '{"name":"Dupont","firstname":"Marie","address":"12 rue des Fleurs","postal_code":"06000","town":"Nice","phone":"0601020304"}'

# Lister et consulter
curl http://localhost:8080/clients
curl http://localhost:8080/clients/1

# Modifier la ville
curl -X PATCH http://localhost:8080/clients/1 \
  -H 'Content-Type: application/json' \
  -d '{"town":"Paris"}'

# Créer un compte épargne pour le client (sans JSON)
curl -X POST http://localhost:8080/clients/1/saving-account

# Lister les comptes du client
curl http://localhost:8080/clients/1/accounts

# Consulter un compte
curl http://localhost:8080/accounts/2

# Supprimer le client et ses comptes si leurs soldes sont à zéro
curl -i -X DELETE http://localhost:8080/clients/1
```
