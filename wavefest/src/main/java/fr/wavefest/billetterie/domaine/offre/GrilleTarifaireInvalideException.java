package fr.wavefest.billetterie.domaine.offre;

import fr.wavefest.billetterie.domaine.commun.RegleMetierEnfreinteException;

public final class GrilleTarifaireInvalideException extends RegleMetierEnfreinteException {
    public GrilleTarifaireInvalideException(String message) {
        super(message);
    }
}
