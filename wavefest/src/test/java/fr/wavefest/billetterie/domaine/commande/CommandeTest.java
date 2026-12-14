package fr.wavefest.billetterie.domaine.commande;

import static fr.wavefest.billetterie.JeuDeDonnees.MAINTENANT;
import static fr.wavefest.billetterie.JeuDeDonnees.alice;
import static fr.wavefest.billetterie.JeuDeDonnees.euros;
import static fr.wavefest.billetterie.JeuDeDonnees.tranche;
import static fr.wavefest.billetterie.JeuDeDonnees.troisJours;
import static fr.wavefest.billetterie.JeuDeDonnees.vip;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import fr.wavefest.billetterie.domaine.commun.CommandeId;
import java.time.Instant;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class CommandeTest {

    private static Commande uneCommandeOuverteA(Instant instant) {
        return Commande.ouvrir(CommandeId.nouveau(), alice(), instant);
    }

    @Nested
    class R1_six_billets_maximum_par_commande {

        @Test
        void R1_refuse_plus_de_6_billets() {
            // Given
            var c = uneCommandeOuverteA(MAINTENANT);
            c.ajouterBillets(troisJours(), tranche(4, 149));
            // When / Then
            assertThatThrownBy(() -> c.ajouterBillets(vip(), tranche(3, 299)))
                    .isInstanceOf(LimiteDeBilletsDepasseeException.class);
            assertThat(c.nombreDeBillets()).isEqualTo(4);
        }

        @Test
        void R1_accepte_6_billets_pile() {
            var c = uneCommandeOuverteA(MAINTENANT);
            c.ajouterBillets(troisJours(), tranche(4, 149));

            c.ajouterBillets(vip(), tranche(2, 299));

            assertThat(c.nombreDeBillets()).isEqualTo(6);
        }

        @Test
        void R1_refuse_7_billets_demandes_d_un_coup() {
            var c = uneCommandeOuverteA(MAINTENANT);

            assertThatThrownBy(() -> c.ajouterBillets(troisJours(), tranche(7, 149)))
                    .isInstanceOf(LimiteDeBilletsDepasseeException.class);
            assertThat(c.lignes()).isEmpty();
        }

        @Test
        void R1_ne_peut_pas_etre_contournee_par_la_liste_des_lignes() {
            var c = uneCommandeOuverteA(MAINTENANT);
            c.ajouterBillets(troisJours(), tranche(6, 149));

            assertThatThrownBy(() -> c.lignes().add(c.lignes().get(0)))
                    .isInstanceOf(UnsupportedOperationException.class);
            assertThat(c.nombreDeBillets()).isEqualTo(6);
        }
    }

    @Test
    void une_commande_s_ouvre_en_cours() {
        var c = uneCommandeOuverteA(MAINTENANT);

        assertThat(c.statut()).isEqualTo(StatutDeCommande.EN_COURS);
        assertThat(c.lignes()).isEmpty();
    }

    @Test
    void le_total_est_la_somme_des_lignes() {
        var c = uneCommandeOuverteA(MAINTENANT);
        c.ajouterBillets(troisJours(), tranche(2, 149));
        c.ajouterBillets(vip(), tranche(1, 299));

        assertThat(c.total()).isEqualTo(euros("597"));
    }
}
