package fr.wavefest.billetterie.domaine.commande;

import fr.wavefest.billetterie.domaine.commun.Montant;
import fr.wavefest.billetterie.domaine.offre.Formule;
import fr.wavefest.billetterie.domaine.offre.Tranche;
import java.util.Objects;

/** Des billets d'une formule, réservés dans une vague donnée. */
public record LigneDeCommande(Formule formule, Tranche tranche) {

    public LigneDeCommande {
        Objects.requireNonNull(formule, "formule");
        Objects.requireNonNull(tranche, "tranche");
    }

    public int nombreDeBillets() {
        return tranche.quantite().valeur();
    }

    public Montant prixUnitaire() {
        return tranche.prixUnitaire();
    }

    public Montant sousTotal() {
        return tranche.sousTotal();
    }
}
