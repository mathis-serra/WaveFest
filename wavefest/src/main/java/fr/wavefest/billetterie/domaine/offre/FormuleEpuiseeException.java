package fr.wavefest.billetterie.domaine.offre;

import fr.wavefest.billetterie.domaine.commun.RegleMetierEnfreinteException;

public final class FormuleEpuiseeException extends RegleMetierEnfreinteException {
    public FormuleEpuiseeException(Formule formule) {
        super(formule.libelle() + " : toutes les vagues sont épuisées");
    }
}
