# TP 15 — Service GraphQL avec Spring Boot

Application pédagogique de gestion de comptes bancaires et de transactions (dépôts et retraits), développée avec Spring Boot et GraphQL.

## Technologies

Java 22 · Spring Boot 4.2.0 · Spring for GraphQL · Spring Web · Spring Data JPA · H2 · Lombok · Maven · IntelliJ IDEA

## Fonctionnalités

| Opération | Type | Description |
|---|---|---|
| `allComptes` | Query | Liste des comptes |
| `compteById` | Query | Recherche par identifiant |
| `totalSolde` | Query | Nombre, somme et moyenne des soldes |
| `saveCompte` | Mutation | Création d’un compte |
| `addTransaction` | Mutation | Dépôt ou retrait et mise à jour du solde |
| `compteTransactions` | Query | Historique d’un compte |
| `allTransactions` | Query | Liste globale des transactions |
| `transactionStats` | Query | Nombre et sommes par type de transaction |

## Architecture

```text
src/main/
├── java/com/example/banque_service/
│   ├── controllers/CompteControllerGraphQL.java
│   ├── dto/TransactionRequest.java
│   ├── entities/
│   │   ├── Compte.java
│   │   ├── TypeCompte.java
│   │   ├── Transaction.java
│   │   └── TypeTransaction.java
│   ├── exceptions/GraphQLExceptionHandler.java
│   ├── repositories/
│   │   ├── CompteRepository.java
│   │   └── TransactionRepository.java
│   └── BanqueServiceApplication.java
└── resources/
    ├── graphql/schema.graphqls
    └── application.properties
```

## Exécution

Ouvrir le dossier du projet contenant `pom.xml` dans IntelliJ IDEA, puis exécuter `BanqueServiceApplication` ou lancer depuis la racine sous Windows :

```powershell
.\mvnw.cmd spring-boot:run
```

- GraphiQL : http://localhost:8083/graphiql
- API : http://localhost:8083/graphql
- Console H2 : http://localhost:8083/h2-console
- JDBC URL : `jdbc:h2:mem:banque` ; utilisateur `sa` ; mot de passe vide.

Le port 8083 remplace le port 8082 du sujet. La base étant en mémoire, les données disparaissent au redémarrage.

## Réalisation et captures d’écran

Les captures proviennent de plusieurs sessions de test ; les identifiants et les soldes ne décrivent donc pas nécessairement un seul état de la base.
<img width="959" height="436" alt="Capture d&#39;écran 2026-12-07 091640" src="https://github.com/user-attachments/assets/73eb2c1f-d077-4764-9d53-e232d6764f90" />
<img width="959" height="272" alt="Capture d&#39;écran 2026-12-07 092107" src="https://github.com/user-attachments/assets/a49c6b72-ec41-408b-840a-7678ad04f807" />
<img width="959" height="438" alt="Capture d&#39;écran 2026-12-07 092113" src="https://github.com/user-attachments/assets/ae7e1110-63ea-4fda-a2af-742ea7732215" />
<img width="695" height="208" alt="Capture d&#39;écran 2026-12-07 092144" src="https://github.com/user-attachments/assets/199cdbce-4558-4ca4-a162-63ec745aa5d8" />
<img width="693" height="233" alt="Capture d&#39;écran 2026-12-07 092158" src="https://github.com/user-attachments/assets/ba7cbda4-69a8-4bb6-84d3-01b5b9fbb21a" />
<img width="884" height="254" alt="Capture d&#39;écran 2026-12-07 092245" src="https://github.com/user-attachments/assets/f2ba4b98-d8cb-43ba-854c-7df7df99d1ce" />
<img width="959" height="505" alt="Capture d&#39;écran 2026-12-07 092307" src="https://github.com/user-attachments/assets/4af1eb53-0518-4267-8146-9b76cae3437b" />
<img width="924" height="236" alt="Capture d&#39;écran 2026-12-07 092424" src="https://github.com/user-attachments/assets/7c0f0e21-422f-42cb-9330-8a14bf4357c4" />
<img width="924" height="270" alt="Capture d&#39;écran 2026-12-07 092509" src="https://github.com/user-attachments/assets/68499857-1950-4925-8197-d76e2bd7678d" />
<img width="884" height="353" alt="Capture d&#39;écran 2026-12-07 092635" src="https://github.com/user-attachments/assets/87b3c3b9-3b23-4984-8822-2e3d5e501657" />
<img width="290" height="384" alt="Capture d&#39;écran 2026-12-07 090919" src="https://github.com/user-attachments/assets/e9580287-a07d-4a9b-8ef8-355356d1c8a7" />


## Exemple de requête de vérification

```graphql
query {
  transactionStats {
    count
    sumDepots
    sumRetraits
  }
}
```

Résultat observé : 2 transactions, 500 en dépôts et 200 en retraits.

## Bilan

Le TP a permis de mettre en place une API GraphQL reliée à H2, de créer des comptes et de gérer les transactions. Les captures confirment notamment la consultation des comptes, les statistiques, l’historique, le retrait et le refus d’un retrait dépassant le solde disponible. Le contrôleur inclut également une validation des montants et une opération transactionnelle pour la cohérence des écritures. Ce projet est un prototype pédagogique, non destiné à la production bancaire.
