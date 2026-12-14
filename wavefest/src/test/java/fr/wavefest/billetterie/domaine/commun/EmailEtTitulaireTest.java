package fr.wavefest.billetterie.domaine.commun;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class EmailEtTitulaireTest {

    @Test
    void un_email_est_normalise_en_minuscules() {
        assertThat(Email.de("  Alice@Example.COM ")).isEqualTo(Email.de("alice@example.com"));
    }

    @Test
    void refuse_un_email_sans_arobase() {
        assertThatThrownBy(() -> Email.de("alice.example.com")).isInstanceOf(EmailInvalideException.class);
    }

    @Test
    void un_titulaire_a_obligatoirement_un_nom() {
        assertThatThrownBy(() -> new Titulaire("Alice", " ", Email.de("alice@example.com")))
                .isInstanceOf(TitulaireInvalideException.class);
    }
}
