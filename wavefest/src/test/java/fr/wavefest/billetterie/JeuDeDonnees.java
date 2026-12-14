package fr.wavefest.billetterie;

import fr.wavefest.billetterie.domaine.commun.Email;
import fr.wavefest.billetterie.domaine.commun.Montant;
import fr.wavefest.billetterie.domaine.commun.Quantite;
import fr.wavefest.billetterie.domaine.commun.Titulaire;
import fr.wavefest.billetterie.domaine.offre.Formule;
import fr.wavefest.billetterie.domaine.offre.NomDeVague;
import fr.wavefest.billetterie.domaine.offre.Tranche;
import java.time.Instant;
import java.util.List;

/** Fabriques partagées par les tests, pour qu'ils se lisent comme l'énoncé métier. */
public final class JeuDeDonnees {

    public static final Instant MAINTENANT = Instant.parse("2027-03-01T10:00:00Z");

    private JeuDeDonnees() {
    }

    public static Titulaire alice() {
        return new Titulaire("Alice", "Martin", Email.de("alice@example.com"));
    }

    public static Titulaire bob() {
        return new Titulaire("Bob", "Durand", Email.de("bob@example.com"));
    }

    public static Formule troisJours() {
        return Formule.PASS_3_JOURS;
    }

    public static Formule vip() {
        return Formule.VIP;
    }

    public static List<Tranche> tranche(int quantite, long prixUnitaire) {
        return List.of(new Tranche(NomDeVague.EARLY_BIRD, Quantite.de(quantite), Montant.euros(prixUnitaire)));
    }

    public static Montant euros(String montant) {
        return Montant.euros(montant);
    }
}
