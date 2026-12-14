package fr.wavefest.billetterie.domaine.commande;

import fr.wavefest.billetterie.domaine.commun.CommandeId;
import fr.wavefest.billetterie.domaine.commun.RegleMetierEnfreinteException;

public final class LimiteDeBilletsDepasseeException extends RegleMetierEnfreinteException {
    public LimiteDeBilletsDepasseeException(CommandeId commande, int maximum, int demandes) {
        super("Commande " + commande + " : " + demandes + " billets demandés, " + maximum + " maximum par commande");
    }
}
