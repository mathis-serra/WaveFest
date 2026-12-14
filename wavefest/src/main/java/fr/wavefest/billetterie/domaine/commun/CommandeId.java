package fr.wavefest.billetterie.domaine.commun;

import java.util.Objects;
import java.util.UUID;

public record CommandeId(UUID valeur) {
    public CommandeId {
        Objects.requireNonNull(valeur, "valeur");
    }

    public static CommandeId nouveau() {
        return new CommandeId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return valeur.toString();
    }
}
