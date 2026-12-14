package fr.wavefest.billetterie.domaine.commun;

public final class EmailInvalideException extends RegleMetierEnfreinteException {
    public EmailInvalideException(String valeur) {
        super("Adresse e-mail invalide : " + valeur);
    }
}
