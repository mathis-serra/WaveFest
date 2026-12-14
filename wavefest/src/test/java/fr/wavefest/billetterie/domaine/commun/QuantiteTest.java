package fr.wavefest.billetterie.domaine.commun;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class QuantiteTest {

    @Test
    void accepte_un_billet() {
        assertThat(Quantite.de(1).valeur()).isEqualTo(1);
    }

    @Test
    void refuse_zero_billet() {
        assertThatThrownBy(() -> Quantite.de(0)).isInstanceOf(QuantiteInvalideException.class);
    }

    @Test
    void refuse_une_quantite_negative() {
        assertThatThrownBy(() -> Quantite.de(-2)).isInstanceOf(QuantiteInvalideException.class);
    }

    @Test
    void deux_quantites_s_additionnent() {
        assertThat(Quantite.de(2).plus(Quantite.de(3))).isEqualTo(Quantite.de(5));
    }
}
