package raclette;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
    @DisplayName("arrondit le prix au centime le plus proche")
    void roundsToTheNearestCent() {
        // 150 g × 24,90 €/kg = 3,735 € → 3,74 €
        assertEquals(374, calculator.cheeseCost("raclette-savoie", 150));
    }

    @Test
    @DisplayName("n'applique pas de remise en dessous de 2 kg")
    void noDiscountBelowTwoKilos() {
        assertEquals(4731, calculator.cheeseCost("raclette-savoie", 1900));
    }

    @Test
    @DisplayName("applique 10 % de remise à partir de 2 kg")
    void tenPercentDiscountFromTwoKilos() {
        // 49,80 € - 4,98 €
        assertEquals(4482, calculator.cheeseCost("raclette-savoie", 2000));
    }

    @Test
    @DisplayName("arrondit la remise au centime inférieur")
    void discountIsRoundedDown() {
        // 52,29 € - 5,22 € (5,229 € arrondi au centime inférieur)
        assertEquals(4707, calculator.cheeseCost("raclette-savoie", 2100));
    }

    @Test
    @DisplayName("refuse une quantité négative")
    void rejectsANegativeQuantity() {
        assertThrows(IllegalArgumentException.class, () -> calculator.cheeseCost("raclette-savoie", -100));
    }

    @Test
    @DisplayName("laisse remonter l'erreur quand le fromage est inconnu")
    void unknownCheese() {
        CheesePriceProvider unknownCheeseStub = cheese -> {
            throw new UnknownCheeseException(cheese);
        };
        PriceCalculator calculator = new PriceCalculator(unknownCheeseStub);

        assertThrows(UnknownCheeseException.class, () -> calculator.cheeseCost("emmental", 1000));
    }
}
