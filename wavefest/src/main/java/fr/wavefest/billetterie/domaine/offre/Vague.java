package fr.wavefest.billetterie.domaine.offre;

import fr.wavefest.billetterie.domaine.commun.Montant;
import java.util.Objects;

/**
 * Période de vente d'une formule, avec un prix et un quota de places.
 * Entité interne à l'agrégat {@link GrilleTarifaire} : ses places ne se modifient
 * que depuis le package offre (méthodes package-private).
 */
public final class Vague {

    private final NomDeVague nom;
    private final Montant prix;
    private final int quota;
    private int placesVendues;

    private Vague(NomDeVague nom, Montant prix, int quota) {
        this.nom = Objects.requireNonNull(nom, "nom");
        this.prix = Objects.requireNonNull(prix, "prix");
        if (quota <= 0) {
            throw new GrilleTarifaireInvalideException("Le quota de la vague " + nom + " doit être positif");
        }
        this.quota = quota;
        this.placesVendues = 0;
    }

    public static Vague ouverte(NomDeVague nom, Montant prix, int quota) {
        return new Vague(nom, prix, quota);
    }

    public NomDeVague nom() {
        return nom;
    }

    public Montant prix() {
        return prix;
    }

    public int quota() {
        return quota;
    }

    public int placesRestantes() {
        return quota - placesVendues;
    }

    public boolean estEpuisee() {
        return placesRestantes() == 0;
    }

    void reserver(int places) {
        if (places > placesRestantes()) {
            throw new IllegalStateException("Invariant violé : réservation au-delà du quota de " + nom);
        }
        placesVendues += places;
    }
}
