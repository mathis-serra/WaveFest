package fr.wavefest.billetterie.domaine.commun;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class MontantTest {

    @Test
    void additionne_sans_erreur_d_arrondi() {
        assertThat(Montant.euros("0.10").plus(Montant.euros("0.20"))).isEqualTo(Montant.euros("0.30"));
    }

    @Test
    void deux_montants_egaux_quelle_que_soit_l_ecriture() {
        assertThat(Montant.euros("149")).isEqualTo(Montant.euros("149.00"));
    }

    @Test
    void refuse_un_montant_negatif() {
        assertThatThrownBy(() -> Montant.euros(-1)).isInstanceOf(MontantInvalideException.class);
    }

    @Test
    void une_soustraction_ne_peut_pas_rendre_le_montant_negatif() {
        assertThatThrownBy(() -> Montant.euros(10).moins(Montant.euros(11)))
                .isInstanceOf(MontantInvalideException.class);
    }

    @Test
    void multiplie_par_un_nombre_de_billets() {
        assertThat(Montant.euros(149).fois(4)).isEqualTo(Montant.euros(596));
    }

    @Test
    void calcule_un_pourcentage_arrondi_au_centime() {
        assertThat(Montant.euros("99.99").pourcentage(5)).isEqualTo(Montant.euros("5.00"));
        assertThat(Montant.euros(149).pourcentage(5)).isEqualTo(Montant.euros("7.45"));
    }

    @Test
    void s_exprime_en_centimes() {
        assertThat(Montant.euros("149.90").enCentimes()).isEqualTo(14990L);
    }
}
