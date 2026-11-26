# Bounded Context Canvas · Billetterie

## Nom et objectif

**Billetterie** : vendre les pass de WaveFest au bon prix grâce aux vagues tarifaires, sans survente, puis gérer la revente officielle entre festivaliers. Elle est la source de vérité sur « qui a droit à quoi, à quel prix ».

## Classification

- Domaine : **core** (la vente par vagues et la revente sont ce qui différencie WaveFest).
- Modèle économique : génère le revenu (ventes + 5 % de commission de revente).
- Évolution : développé en interne, règles qui changent chaque année (tarifs, quotas, vagues).

## Rôle

**Moteur de règles** : elle prend les décisions métier (vague active, quota, plafond de revente, expiration). Elle publie ses décisions sous forme d'événements pour les autres contextes.

## Langage ubiquitaire (10 termes clés)

| Terme | Sens dans la Billetterie |
|---|---|
| **Pass** | Produit vendu : 1 jour, 3 jours ou VIP. |
| **Vague** | Période de vente à prix fixe et quota limité (Early, Regular, Last minute). |
| **Quota** | Nombre maximum de pass vendables dans une vague. |
| **Commande** | Panier d'au plus 6 billets, à payer sous 15 minutes. |
| **Billet** | Un droit acheté avec son prix et son titulaire. (Pas un QR : c'est le sens du Contrôle d'accès.) |
| **Titulaire** | Le festivalier dont le nom figure sur le billet. |
| **Changement de nom** | Modification gratuite du titulaire jusqu'à J-7. |
| **Offre de revente** | Billet mis en vente sur la bourse officielle. |
| **Prix plafond** | Prix de revente maximum, égal au prix d'achat. |
| **Remboursement du jour** | Remboursement à 50 % des pass 1 jour d'un jour dont la tête d'affiche est annulée. |

À ne pas dire : « ticket », « order », « tarif » pour « vague ».

## Règles métier (invariants)

1. Il y a 3 types de pass : 1 jour, 3 jours, VIP.
2. Une vague est active entre sa date d'ouverture et sa date de clôture, ou jusqu'à épuisement de son quota.
3. On ne vend jamais plus de places que le quota de la vague (pas de survente).
4. Une commande contient au plus **6 billets**.
5. Une commande non payée sous **15 minutes** expire et **libère ses places**.
6. Les billets sont nominatifs. Le changement de nom est gratuit jusqu'à J-7.
7. Revente : prix ≤ prix d'achat, commission de 5 %, billet non composté (hypothèse de travail : avant J-1, voir l'exemple du cours).
8. Si une tête d'affiche est annulée, les pass 1 jour du jour concerné sont remboursés à **50 %**.
9. Un billet remboursé ne peut plus être revendu ni utilisé.

## Communication entrante

| Type | Message | Émetteur |
|---|---|---|
| Requête | `ConsulterGrilleDesPrix` | Festivalier |
| Commande | `ComposerCommande`, `ReserverPlaces`, `PayerCommande`, `ExpirerCommande`, `ChangerTitulaire` | Festivalier / horloge |
| Commande | `MettreEnRevente`, `AcheterBilletRevendu`, `RetirerOffreDeRevente` | Festivalier / politique |
| Commande | `ClôturerVague`, `OuvrirVagueSuivante`, `LancerRemboursementDuJour` | Horloge / politique / Programmation |
| Événement reçu | `ConcertAnnulé` (avec drapeau « tête d'affiche », jour) | Programmation |
| Retour externe | `PaiementConfirmé`, `PaiementRefusé`, `RemboursementEffectué`, `RemboursementÉchoué` | PSP, via l'ACL |

## Communication sortante

| Événement publié | Destinataire | Utilité |
|---|---|---|
| `BilletsÉmis`, `NomDuTitulaireChangé` | Contrôle d'accès, Notification | Créer / mettre à jour le QR, envoyer la confirmation. |
| `BilletRevendu`, `BilletRéémis` | Contrôle d'accès | Invalider l'ancien QR, émettre le nouveau. |
| `RemboursementEffectué` | Contrôle d'accès, Notification | Invalider le billet, prévenir le festivalier. |
| `VagueClôturée`, `VagueOuverte` | Programmation (information) | Suivre l'avancement des ventes. |

Appels sortants : paiement et remboursement vers le PSP, uniquement via l'ACL.

## Dépendances

- Amont : Programmation (Customer / Supplier), PSP (ACL).
- Aval : Contrôle d'accès, Notification (OHS + Published Language).

## Décisions et hypothèses prises

- Le quota est porté par la **Vague**, l'agrégat qui protège « pas de survente » ; la Commande ne fait que demander des places.
- La revente reste dans la Billetterie (même billet, même prix).
- Le remboursement du jour est un agrégat à part (**Remboursement du jour**) : il garde la trace de la campagne et de ses billets.

## Questions ouvertes (à poser au métier)

1. Le quota est-il **par vague** ou **par type de pass dans chaque vague** ?
2. Les vagues s'enchaînent-elles automatiquement, ou le programmateur décide-t-il de l'ouverture ?
3. Combien d'essais de paiement avant d'abandonner ? Le temps passé sur la page 3D Secure compte-t-il dans les 15 minutes ?
4. Annulation d'une tête d'affiche : que deviennent les pass **3 jours** et **VIP** qui incluent ce jour ?
5. Billet déjà revendu : qui est remboursé (acheteur actuel ?), sur quelle base (prix payé par l'acheteur ?), et la commission de 5 % est-elle rendue ?
6. Qui paie les frais du PSP sur un remboursement ?
7. Un quota rouvre-t-il quand des places sont libérées après l'expiration d'une commande ?
8. Invitations presse et revente d'un pass VIP : dans ou hors Billetterie ?

*Ces questions sont des hypothèses à valider : aucune réponse du métier n'est supposée connue.*
