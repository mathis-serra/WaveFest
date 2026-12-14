package fr.wavefest.billetterie.domaine.commun;

public final class MontantInvalideException extends RegleMetierEnfreinteException {
    public MontantInvalideException(String message) {
        super(message);
    }
}
