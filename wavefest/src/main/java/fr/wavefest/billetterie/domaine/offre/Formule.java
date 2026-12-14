package fr.wavefest.billetterie.domaine.offre;

/** Type de pass vendu par le festival. */
public enum Formule {
    PASS_1_JOUR("Pass 1 jour"),
    PASS_3_JOURS("Pass 3 jours"),
    VIP("Pass VIP");

    private final String libelle;

    Formule(String libelle) {
        this.libelle = libelle;
    }

    public String libelle() {
        return libelle;
    }
}
