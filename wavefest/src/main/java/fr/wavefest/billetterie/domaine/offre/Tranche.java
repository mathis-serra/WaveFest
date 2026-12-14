package fr.wavefest.billetterie.domaine.offre;

import fr.wavefest.billetterie.domaine.commun.Montant;
import fr.wavefest.billetterie.domaine.commun.Quantite;
import java.util.Objects;

/** Billets réservés dans une même vague, donc au même prix unitaire. */
public record Tranche(NomDeVague vague, Quantite quantite, Montant prixUnitaire) {

    public Tranche {
        Objects.requireNonNull(vague, "vague");
        Objects.requireNonNull(quantite, "quantite");
        Objects.requireNonNull(prixUnitaire, "prixUnitaire");
    }

    public Montant sousTotal() {
        return prixUnitaire.fois(quantite.valeur());
    }
}
