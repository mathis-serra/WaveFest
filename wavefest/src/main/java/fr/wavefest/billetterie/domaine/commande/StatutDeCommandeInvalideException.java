package fr.wavefest.billetterie.domaine.commande;

import fr.wavefest.billetterie.domaine.commun.CommandeId;
import fr.wavefest.billetterie.domaine.commun.RegleMetierEnfreinteException;

public final class StatutDeCommandeInvalideException extends RegleMetierEnfreinteException {
    public StatutDeCommandeInvalideException(CommandeId commande, StatutDeCommande attendu, StatutDeCommande actuel) {
        super("Commande " + commande + " : statut " + actuel + ", attendu " + attendu);
    }
}
