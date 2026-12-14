package fr.wavefest.billetterie.domaine.commun;

/** Nombre de billets demandés ou réservés. Toujours strictement positif. */
public record Quantite(int valeur) {

    public Quantite {
        if (valeur <= 0) {
            throw new QuantiteInvalideException(valeur);
        }
    }

    public static Quantite de(int valeur) {
        return new Quantite(valeur);
    }

    public Quantite plus(Quantite autre) {
        return new Quantite(valeur + autre.valeur);
    }

    @Override
    public String toString() {
        return String.valueOf(valeur);
    }
}
