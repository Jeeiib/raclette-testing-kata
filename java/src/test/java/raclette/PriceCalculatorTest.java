package raclette;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

class PriceCalculatorTest {

    /**
     * Doublure de test de type « stub » : elle renvoie toujours le même prix,
     * sans lire de fichier. CheesePriceProvider n'a qu'une méthode, une lambda suffit.
     */
    private final CheesePriceProvider stubPrice2490 = cheese -> 2490;

    private final PriceCalculator calculator = new PriceCalculator(stubPrice2490);

    @Test
    @DisplayName("calcule le prix d'un kilo de fromage")
    void priceOfOneKilo() {
        // Act
        int cost = calculator.cheeseCost("raclette-savoie", 1000);

        // Assert
        assertEquals(2490, cost);
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("arrondit le prix au centime le plus proche")
    void roundsToTheNearestCent() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("n'applique pas de remise en dessous de 2 kg")
    void noDiscountBelowTwoKilos() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("applique 10 % de remise à partir de 2 kg")
    void tenPercentDiscountFromTwoKilos() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("arrondit la remise au centime inférieur")
    void discountIsRoundedDown() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("refuse une quantité négative")
    void rejectsANegativeQuantity() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("laisse remonter l'erreur quand le fromage est inconnu")
    void unknownCheese() {
        // À vous de jouer !
        fail("Test à écrire");
    }
}
