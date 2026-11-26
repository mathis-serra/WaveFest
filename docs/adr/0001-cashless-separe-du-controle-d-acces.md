# ADR 001 : Le Cashless est séparé du Contrôle d'accès

- Statut : accepté
- Date : 2026-11-26
- Contextes concernés : Cashless, Contrôle d'accès

## Contexte

À l'entrée, le billet est échangé contre un bracelet RFID : 1 bracelet = 1 festivalier. Ce même bracelet sert ensuite de porte-monnaie cashless, rechargeable en ligne ou sur place. Le bracelet sert donc à la fois à **entrer** et à **payer**, ce qui pousse à n'en faire qu'un seul contexte. C'est la frontière la plus discutable de la Context Map.

Ce que dit le métier, par contexte :

| | Contrôle d'accès | Cashless |
|---|---|---|
| Question centrale | Cette personne peut-elle entrer maintenant ? | Combien reste-t-il, et puis-je payer ? |
| Règles | 1 bracelet = 1 festivalier, jauge, usage unique par jour | Solde, rechargement, remboursement jusqu'à 15 jours après le festival, frais 1,50 € |
| Acteurs | Agents d'accueil, régisseur | Barmans, festivaliers, finance |
| Durée de vie | Le temps du festival | Jusqu'à 15 jours **après** le festival |
| Tolérance à la panne | Aucune : une file de 40 000 personnes ne peut pas attendre | Un bar peut encaisser en mode dégradé |

## Options envisagées

1. **Un seul contexte « Bracelet »** regroupant accès et portefeuille.
2. **Deux contextes en Partnership** : le Contrôle d'accès possède l'identité du bracelet, le Cashless possède le portefeuille.
3. **Deux contextes avec un Shared Kernel « Bracelet »** : un modèle de bracelet commun, géré par les deux équipes.

## Décision

**Option 2** : deux contextes en **Partnership**, parce que :

- Les **règles et le vocabulaire diffèrent** : « composter » et « jauge » d'un côté, « solde » et « rechargement » de l'autre. Un seul modèle mélangerait les deux langages.
- Les **rythmes de vie sont différents** : l'accès s'arrête avec le festival, alors que le remboursement du solde dure 15 jours de plus.
- La **panne de l'un ne doit pas bloquer l'autre** : le portefeuille peut tomber, l'entrée doit continuer.
- Les deux équipes doivent pourtant **réussir ensemble** (un bracelet activé à l'entrée doit être utilisable aux bars) : c'est exactement le cas d'usage d'un Partnership.

Le Contrôle d'accès possède l'**identité** du bracelet (activation, 1 bracelet = 1 festivalier). Le Cashless référence le bracelet par un **identifiant opaque** et ne connaît rien du billet ni du QR. Le lien passe par les événements `BraceletActivé` et `BraceletDésactivé`.

L'option 3 est écartée : un modèle partagé oblige à négocier chaque changement à deux, et l'on a déjà vu que les deux côtés évoluent à des rythmes différents.

## Conséquences

**Plus simple**
- Chaque modèle reste petit et exprime un seul langage.
- Le Cashless peut évoluer (nouveaux moyens de recharge, remboursements) sans toucher aux portiques.
- Une panne du Cashless n'empêche plus les entrées.

**Plus difficile**
- Il faut garder cohérents le bracelet côté accès et le portefeuille côté Cashless. Cas délicat : bracelet **perdu ou remplacé** (le solde doit suivre). Cela demande un protocole entre les deux équipes.
- Le Partnership impose une planification et des tests d'intégration communs.
- Les deux contextes manipulent la même notion physique (le bracelet) sous deux modèles : risque de dérive si le glossaire n'est pas tenu à jour.

**Compromis assumé** : on accepte une coordination permanente entre deux équipes contre l'isolation des pannes et la clarté des modèles.

**À revoir si** : le métier demande un bracelet à règles très imbriquées (par exemple un accès conditionné au solde), ce qui pencherait pour l'option 1.
