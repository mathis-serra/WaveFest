package fr.wavefest.billetterie.domaine.offre;

import static fr.wavefest.billetterie.JeuDeDonnees.euros;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class GrilleTarifaireTest {

    private static Vague early(int quota) {
        return Vague.ouverte(NomDeVague.EARLY_BIRD, euros("149"), quota);
    }

    private static Vague regular(int quota) {
        return Vague.ouverte(NomDeVague.REGULAR, euros("179"), quota);
    }

    private static Vague lastMinute(int quota) {
        return Vague.ouverte(NomDeVague.LAST_MINUTE, euros("209"), quota);
    }

    private static Vague epuisee(Vague vague) {
        vague.reserver(vague.quota());
        return vague;
    }

    @Nested
    class R2_le_prix_depend_de_la_vague_active {

        @Test
        void R2_le_prix_est_celui_de_la_premiere_vague_tant_qu_elle_a_des_places() {
            var grille = GrilleTarifaire.pour(Formule.PASS_3_JOURS, early(10), regular(100), lastMinute(50));

            assertThat(grille.vagueActive().nom()).isEqualTo(NomDeVague.EARLY_BIRD);
            assertThat(grille.prixActuel()).isEqualTo(euros("149"));
        }

        @Test
        void R2_avec_une_seule_place_early_restante_le_prix_reste_early() {
            var presqueEpuisee = early(10);
            presqueEpuisee.reserver(9);
            var grille = GrilleTarifaire.pour(Formule.PASS_3_JOURS, presqueEpuisee, regular(100));

            assertThat(grille.prixActuel()).isEqualTo(euros("149"));
        }

        @Test
        void R2_le_prix_passe_au_tarif_regular_quand_early_est_epuisee() {
            var grille = GrilleTarifaire.pour(Formule.PASS_3_JOURS,
                    epuisee(early(10)), regular(100), lastMinute(50));

            assertThat(grille.vagueActive().nom()).isEqualTo(NomDeVague.REGULAR);
            assertThat(grille.prixActuel()).isEqualTo(euros("179"));
        }

        @Test
        void R2_le_prix_passe_au_tarif_last_minute_quand_regular_est_epuisee() {
            var grille = GrilleTarifaire.pour(Formule.PASS_3_JOURS,
                    epuisee(early(10)), epuisee(regular(100)), lastMinute(50));

            assertThat(grille.prixActuel()).isEqualTo(euros("209"));
        }

        @Test
        void R2_plus_de_prix_quand_toutes_les_vagues_sont_epuisees() {
            var grille = GrilleTarifaire.pour(Formule.VIP, epuisee(early(1)), epuisee(regular(1)));

            assertThatThrownBy(grille::prixActuel).isInstanceOf(FormuleEpuiseeException.class);
        }
    }

    @Test
    void une_grille_ne_peut_pas_avoir_deux_fois_la_meme_vague() {
        assertThatThrownBy(() -> GrilleTarifaire.pour(Formule.VIP, early(10), early(10)))
                .isInstanceOf(GrilleTarifaireInvalideException.class);
    }

    @Test
    void une_vague_a_un_quota_positif() {
        assertThatThrownBy(() -> early(0)).isInstanceOf(GrilleTarifaireInvalideException.class);
    }
}
