package fr.wavefest.billetterie.domaine.commun;

public final class QuantiteInvalideException extends RegleMetierEnfreinteException {
    public QuantiteInvalideException(int valeur) {
        super("Une quantité de billets doit être strictement positive (reçu : " + valeur + ")");
    }
}
