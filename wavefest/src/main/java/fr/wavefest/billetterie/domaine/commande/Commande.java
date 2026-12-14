package fr.wavefest.billetterie.domaine.commande;

import fr.wavefest.billetterie.domaine.commun.CommandeId;
import fr.wavefest.billetterie.domaine.commun.Montant;
import fr.wavefest.billetterie.domaine.commun.Titulaire;
import fr.wavefest.billetterie.domaine.offre.Formule;
import fr.wavefest.billetterie.domaine.offre.Tranche;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Agrégat : le panier d'un acheteur.
 *
 * <ul>
 *   <li>R1 : 6 billets maximum par commande, toutes formules confondues.</li>
 * </ul>
 */
public final class Commande {

    public static final int MAXIMUM_DE_BILLETS = 6;

    private final CommandeId id;
    private final Titulaire acheteur;
    private final Instant ouverteLe;
    private final List<LigneDeCommande> lignes = new ArrayList<>();
    private StatutDeCommande statut;

    private Commande(CommandeId id, Titulaire acheteur, Instant ouverteLe) {
        this.id = Objects.requireNonNull(id, "id");
        this.acheteur = Objects.requireNonNull(acheteur, "acheteur");
        this.ouverteLe = Objects.requireNonNull(ouverteLe, "ouverteLe");
        this.statut = StatutDeCommande.EN_COURS;
    }

    public static Commande ouvrir(CommandeId id, Titulaire acheteur, Instant maintenant) {
        return new Commande(id, acheteur, maintenant);
    }

    /** R1 : refuse toute demande qui ferait dépasser 6 billets. Rien n'est ajouté en cas de refus. */
    public void ajouterBillets(Formule formule, List<Tranche> tranches) {
        Objects.requireNonNull(formule, "formule");
        exigerStatut(StatutDeCommande.EN_COURS);
        if (tranches == null || tranches.isEmpty()) {
            throw new IllegalArgumentException("Il faut au moins une tranche de billets");
        }
        int demandes = tranches.stream().mapToInt(t -> t.quantite().valeur()).sum();
        if (nombreDeBillets() + demandes > MAXIMUM_DE_BILLETS) {
            throw new LimiteDeBilletsDepasseeException(id, MAXIMUM_DE_BILLETS, nombreDeBillets() + demandes);
        }
        tranches.forEach(tranche -> lignes.add(new LigneDeCommande(formule, tranche)));
    }

    public int nombreDeBillets() {
        return lignes.stream().mapToInt(LigneDeCommande::nombreDeBillets).sum();
    }

    public Montant total() {
        return lignes.stream().map(LigneDeCommande::sousTotal).reduce(Montant.ZERO, Montant::plus);
    }

    public CommandeId id() {
        return id;
    }

    public Titulaire acheteur() {
        return acheteur;
    }

    public Instant ouverteLe() {
        return ouverteLe;
    }

    public StatutDeCommande statut() {
        return statut;
    }

    /** Copie non modifiable : impossible de contourner R1 par {@code lignes().add(...)}. */
    public List<LigneDeCommande> lignes() {
        return List.copyOf(lignes);
    }

    private void exigerStatut(StatutDeCommande attendu) {
        if (statut != attendu) {
            throw new StatutDeCommandeInvalideException(id, attendu, statut);
        }
    }
}
