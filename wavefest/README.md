# WaveFest — Billetterie (TP3)

Implémentation du contexte **Billetterie** en Java 17 pur (aucun framework), en DDD et architecture hexagonale.
Tests : JUnit 5 + AssertJ.

## Lancer

```bash
cd wavefest
mvn test
```

Prérequis : JDK 17 ou plus, Maven 3.8 ou plus.

## Avancement

| Règle | Énoncé | Code | Tests | État |
|---|---|---|---|---|
| R1 | 6 billets maximum par commande | `Commande.ajouterBillets` | `CommandeTest` | ✅ |
| R2 | Le prix dépend de la vague active | `GrilleTarifaire.vagueActive / prixActuel` | `GrilleTarifaireTest` | ✅ |
| R3 | Quota épuisé : vague suivante | `GrilleTarifaire.reserver` | `GrilleTarifaireTest` | à faire |
| R4 | Non payée sous 15 min : places libérées | `Commande`, `ExpirerCommandesUseCase` | `CommandeTest` | à faire |
| R5 | Changement de nom gratuit jusqu'à J-7 | `Billet.changerTitulaire` | `BilletTest` | à faire |
| R6 | Revente ≤ prix d'achat, commission 5 % | `Billet`, `OffreDeRevente` | `BilletTest` | à faire |

## Architecture

```
fr/wavefest/billetterie/
└── domaine/            aucun import hors JDK et domaine
    ├── commun/         Montant, Quantite, Email, Titulaire, identifiants
    ├── offre/          GrilleTarifaire (agrégat), Vague, Tranche, Formule
    └── commande/       Commande (agrégat), LigneDeCommande
```

Règles de conception : Value Objects partout (l'argent est un `Montant`, jamais un `double`),
aucun setter public, les règles vivent dans les agrégats.
