# TP 15 — Service GraphQL avec Spring Boot

## Tests GraphQL avec GraphiQL

Démarrer l’application Spring Boot, puis ouvrir GraphiQL à l’adresse :

<http://localhost:8082/graphiql>

Les résultats ci-dessous correspondent aux tests exécutés dans GraphiQL.

### 1. Créer un compte

```graphql
mutation {
  saveCompte(compte: {
    solde: 1500.0
    dateCreation: "2026-12-01"
    type: COURANT
  }) {
    id
    solde
    dateCreation
    type
  }
}
```

Réponse obtenue :

```json
{
  "data": {
    "saveCompte": {
      "id": "1",
      "solde": 1500,
      "dateCreation": "2026-12-01",
      "type": "COURANT"
    }
  }
}
```

### 2. Récupérer tous les comptes

```graphql
query {
  allComptes {
    id
    solde
    dateCreation
    type
  }
}
```

Réponse obtenue :

```json
{
  "data": {
    "allComptes": [
      {
        "id": "1",
        "solde": 1500,
        "dateCreation": "2026-12-01",
        "type": "COURANT"
      }
    ]
  }
}
```

> La base H2 configurée en mémoire est réinitialisée au redémarrage de l’application. Si elle est vide, exécuter d’abord la mutation de création du compte.
