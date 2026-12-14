package fr.wavefest.billetterie.domaine.commun;

/** Racine de toutes les violations de règles métier de la Billetterie. */
public abstract class RegleMetierEnfreinteException extends RuntimeException {
    protected RegleMetierEnfreinteException(String message) {
        super(message);
    }
}
