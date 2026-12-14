package fr.wavefest.billetterie.domaine.commun;

import java.util.Objects;

/** Personne dont le nom figure sur un billet (ou qui passe une commande). */
public record Titulaire(String prenom, String nom, Email email) {

    public Titulaire {
        if (prenom == null || prenom.isBlank()) {
            throw new TitulaireInvalideException("Le prénom du titulaire est obligatoire");
        }
        if (nom == null || nom.isBlank()) {
            throw new TitulaireInvalideException("Le nom du titulaire est obligatoire");
        }
        Objects.requireNonNull(email, "email");
        prenom = prenom.trim();
        nom = nom.trim();
    }

    @Override
    public String toString() {
        return prenom + " " + nom + " <" + email + ">";
    }
}
