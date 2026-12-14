package fr.wavefest.billetterie.domaine.commun;

import java.util.Locale;
import java.util.regex.Pattern;

/** Adresse e-mail d'un acheteur ou d'un titulaire, normalisée en minuscules. */
public record Email(String valeur) {

    private static final Pattern FORMAT = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public Email {
        if (valeur == null || !FORMAT.matcher(valeur.trim()).matches()) {
            throw new EmailInvalideException(valeur);
        }
        valeur = valeur.trim().toLowerCase(Locale.ROOT);
    }

    public static Email de(String valeur) {
        return new Email(valeur);
    }

    @Override
    public String toString() {
        return valeur;
    }
}
