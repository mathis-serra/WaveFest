package fr.wavefest.billetterie.domaine.commun;

import java.util.Objects;
import java.util.UUID;

public record BilletId(UUID valeur) {
    public BilletId {
        Objects.requireNonNull(valeur, "valeur");
    }

    public static BilletId nouveau() {
        return new BilletId(UUID.randomUUID());
    }

    @Override
    public String toString() {
        return valeur.toString();
    }
}
