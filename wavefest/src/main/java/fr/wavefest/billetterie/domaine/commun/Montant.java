package fr.wavefest.billetterie.domaine.commun;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Somme d'argent en euros, au centime près. Jamais négative.
 * Value Object : immuable, égalité par valeur, arithmétique exacte (pas de double).
 */
public record Montant(BigDecimal valeur) implements Comparable<Montant> {

    public static final Montant ZERO = new Montant(BigDecimal.ZERO);

    public Montant {
        Objects.requireNonNull(valeur, "valeur");
        if (valeur.signum() < 0) {
            throw new MontantInvalideException("Un montant ne peut pas être négatif : " + valeur);
        }
        valeur = valeur.setScale(2, RoundingMode.HALF_UP);
    }

    public static Montant euros(long euros) {
        return new Montant(BigDecimal.valueOf(euros));
    }

    public static Montant euros(String euros) {
        return new Montant(new BigDecimal(euros));
    }

    public Montant plus(Montant autre) {
        return new Montant(valeur.add(autre.valeur));
    }

    public Montant moins(Montant autre) {
        return new Montant(valeur.subtract(autre.valeur));
    }

    public Montant fois(int facteur) {
        return new Montant(valeur.multiply(BigDecimal.valueOf(facteur)));
    }

    /** Pourcentage de ce montant, arrondi au centime (arrondi commercial). */
    public Montant pourcentage(int pourcent) {
        return new Montant(valeur.multiply(BigDecimal.valueOf(pourcent))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP));
    }

    public boolean estSuperieurA(Montant autre) {
        return compareTo(autre) > 0;
    }

    public long enCentimes() {
        return valeur.movePointRight(2).longValueExact();
    }

    @Override
    public int compareTo(Montant autre) {
        return valeur.compareTo(autre.valeur);
    }

    @Override
    public String toString() {
        return valeur.toPlainString() + " €";
    }
}
