package fr.wavefest.billetterie.domaine.offre;

import fr.wavefest.billetterie.domaine.commun.Montant;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Agrégat : les vagues de vente d'une formule, dans leur ordre d'ouverture.
 *
 * <ul>
 *   <li>R2 : le prix est celui de la vague active (la première non épuisée).</li>
 * </ul>
 */
public final class GrilleTarifaire {

    private final Formule formule;
    private final List<Vague> vagues;

    private GrilleTarifaire(Formule formule, List<Vague> vagues) {
        this.formule = Objects.requireNonNull(formule, "formule");
        if (vagues == null || vagues.isEmpty()) {
            throw new GrilleTarifaireInvalideException("Une grille tarifaire a au moins une vague");
        }
        Set<NomDeVague> noms = EnumSet.noneOf(NomDeVague.class);
        for (Vague vague : vagues) {
            if (!noms.add(vague.nom())) {
                throw new GrilleTarifaireInvalideException("Vague en double : " + vague.nom());
            }
        }
        this.vagues = List.copyOf(vagues);
    }

    public static GrilleTarifaire pour(Formule formule, Vague... vaguesDansLOrdre) {
        return new GrilleTarifaire(formule, List.of(vaguesDansLOrdre));
    }

    public Formule formule() {
        return formule;
    }

    /** R2 : la vague active est la première qui a encore des places. */
    public Vague vagueActive() {
        return vagues.stream()
                .filter(vague -> !vague.estEpuisee())
                .findFirst()
                .orElseThrow(() -> new FormuleEpuiseeException(formule));
    }

    /** R2 : le prix affiché est celui de la vague active. */
    public Montant prixActuel() {
        return vagueActive().prix();
    }

    public int placesRestantes() {
        return vagues.stream().mapToInt(Vague::placesRestantes).sum();
    }
}
