# Context Map · WaveFest

![Context Map](context-map.png)

> U = amont (impose son modèle), D = aval (subit les changements). Le pattern est écrit sur le lien.

## 1. Bounded Contexts (6)

Chaque frontière est justifiée par le **langage et les règles**, pas par la technique.

| Contexte | Objectif (une phrase) | Classification | Pourquoi une frontière ici (signal DDD) |
|---|---|---|---|
| **Billetterie** | Vendre les pass au bon prix, par vagues, sans survente, et gérer la revente officielle. | Core | « Billet » = un droit acheté (type, vague, prix, titulaire). Événement pivot « Paiement confirmé ». Les tarifs changent chaque année. |
| **Contrôle d'accès** | Décider en quelques secondes si un porteur peut entrer, et lier un bracelet à un festivalier. | Supporting | « Billet » = un QR à composter une seule fois. Acteurs : agents d'accueil. Événement pivot « Entrée validée ». Doit fonctionner même si le reste est en panne. |
| **Cashless** | Gérer le portefeuille attaché au bracelet : rechargement, paiement aux bars, remboursement du solde. | Core | Le mot « billet » n'existe pas, on parle de bracelet et de solde. Règles propres (frais 1,50 €, 15 jours après le festival). Vit plus longtemps que l'accès. |
| **Programmation** | Tenir le programme : artistes, scènes, horaires, têtes d'affiche, annulations. | Supporting | Acteur : programmateur. Change chaque année. Seul propriétaire de « Concert annulé ». |
| **Notification** | Envoyer les e-mails et messages aux festivaliers à partir d'événements métier. | Generic | Aucune règle métier propre. Un SaaS d'e-mailing est acheté. |
| **Bénévolat** | Planifier les 800 bénévoles : missions, plannings, accréditations. | Supporting | Acteurs et vocabulaire propres (mission, créneau, référent). Aucun besoin de partager un modèle avec la vente. |

Hors périmètre (systèmes externes) : **PSP** (paiement, API non modifiable) et **SaaS d'e-mailing**.

Pourquoi pas plus de contextes ? « Revente » reste dans la Billetterie : elle manipule le même billet, la même commande et le même prix que la vente. La séparer obligerait à synchroniser deux modèles du même droit. Voir aussi l'[ADR 0001](adr/0001-cashless-separe-du-controle-d-acces.md) pour la frontière la plus discutable.

## 2. Relations

| # | Amont (U) | Aval (D) | Pattern | Ce qui circule | Pourquoi ce pattern | Si l'amont change son modèle |
|---|---|---|---|---|---|---|
| 1 | Programmation | Billetterie | **Customer / Supplier** | Événements `ConcertAnnulé`, jours et têtes d'affiche du programme | La Billetterie a besoin du programme pour définir les pass 1 jour et peut peser sur les priorités de Programmation (ex. publier l'annulation avec le drapeau « tête d'affiche »). Équipes qui se parlent. | Négocié lors de la planification commune. Les tests d'acceptation de l'aval servent de contrat. |
| 2 | Billetterie | Contrôle d'accès | **Open Host Service + Published Language** | Événements `BilletsÉmis`, `BilletRevendu`, `BilletRéémis`, `NomDuTitulaireChangé`, `RemboursementEffectué` (schéma JSON versionné) | Un amont sert plusieurs consommateurs. Contrôle d'accès traduit vers son propre `Billet` (QR, jour valide). | Le schéma est versionné : l'aval migre à son rythme, l'ancienne version reste servie. |
| 3 | Contrôle d'accès | Cashless | **Partnership** (symétrique, pas de U/D) | `BraceletActivé`, `BraceletDésactivé`, identifiant opaque du bracelet | Le bracelet sert à entrer **et** à payer : les deux équipes réussissent ou échouent ensemble (cf. ADR 0001). | Planification commune, tests d'intégration partagés. |
| 4 | PSP (externe) | Billetterie | **Anticorruption Layer** (côté Billetterie) | Appel de paiement et remboursement, retours `succeeded` / `failed` | Modèle imposé (centimes, statuts techniques, anglais). Rien du vocabulaire du PSP ne doit entrer dans le domaine. | Seul l'adapter est réécrit. Le domaine ne bouge pas. |
| 5 | PSP (externe) | Cashless | **Anticorruption Layer** (côté Cashless) | Rechargement en ligne, remboursement du solde | Même raison. Une ACL par contexte pour ne pas créer un modèle partagé. | Seul l'adapter du Cashless est réécrit. |
| 6 | Billetterie | Notification | **OHS + Published Language** | `BilletsÉmis`, `RemboursementEffectué` | Notification ne connaît que des messages à envoyer, pas le modèle de vente. | Version du schéma d'événement. |
| 7 | Cashless | Notification | **OHS + Published Language** | `RechargementConfirmé`, `SoldeRemboursé` | Idem. | Idem. |
| 8 | SaaS e-mailing (externe) | Notification | **Conformist** | Appel API d'envoi | Le SaaS ne bougera pas pour nous. Notification est un contexte generic sans règle métier : adopter son modèle coûte peu. | On s'adapte, impact limité à Notification. |
| 9 | Bénévolat | (aucun) | **Separate Ways** | Rien en direct (export manuel des listes si besoin) | Intégrer coûterait plus cher que dupliquer : le bénévolat n'a aucune règle partagée avec la vente. | Sans objet. |

## 3. Choix écartés

- **Shared Kernel** (`Montant`, `Devise`) : refusé. Une modification serait négociée entre trois équipes pour un gain minime. Chaque contexte a son `Montant`.
- **Un seul contexte « Bracelet »** : écarté, voir l'ADR 0001.
- **Une ACL unique partagée entre Billetterie et Cashless** : écartée, elle deviendrait un modèle de paiement commun et un point de couplage.

## 4. Lecture rapide pour la restitution

1. Deux cœurs de valeur : Billetterie et Cashless. C'est là que va le DDD complet.
2. Le PSP est toujours derrière une ACL : le domaine ne voit jamais son vocabulaire.
3. La seule relation symétrique est le Partnership autour du bracelet.
4. Le flux dominant va de Billetterie vers les autres, en événements publiés.
