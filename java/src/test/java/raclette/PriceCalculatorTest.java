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
        // 150 g à 24,90 €/kg = 373,5 centimes -> 374 ; 1 g = 2,49 centimes -> 2
        assertEquals(374, calculator.cheeseCost("raclette-savoie", 150));
        assertEquals(2, calculator.cheeseCost("raclette-savoie", 1));
    }

    @Test
    @DisplayName("n'applique pas de remise en dessous de 2 kg")
    void noDiscountBelowTwoKilos() {
        // 1999 g = 4977,51 centimes -> 4978, sans remise
        assertEquals(4978, calculator.cheeseCost("raclette-savoie", 1999));
    }

    @Test
    @DisplayName("applique 10 % de remise à partir de 2 kg")
    void tenPercentDiscountFromTwoKilos() {
        // Pile sur le seuil : 2000 g = 4980 centimes, remise de 498
        assertEquals(4482, calculator.cheeseCost("raclette-savoie", 2000));
    }

    @Test
    @DisplayName("arrondit la remise au centime inférieur")
    void discountIsRoundedDown() {
        // 2100 g = 5229 centimes ; remise 522,9 -> 522 ; 5229 - 522 = 4707
        assertEquals(4707, calculator.cheeseCost("raclette-savoie", 2100));
    }

    @Test
    @DisplayName("refuse une quantité négative")
    void rejectsANegativeQuantity() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> calculator.cheeseCost("raclette-savoie", -1));

        assertEquals("La quantité de fromage ne peut pas être négative", error.getMessage());
    }

    @Test
    @DisplayName("laisse remonter l'erreur quand le fromage est inconnu")
    void unknownCheese() {
        CheesePriceProvider catalogWithoutCheese = cheese -> {
            throw new UnknownCheeseException(cheese);
        };
        PriceCalculator calculatorWithoutCheese = new PriceCalculator(catalogWithoutCheese);

        UnknownCheeseException error = assertThrows(UnknownCheeseException.class,
                () -> calculatorWithoutCheese.cheeseCost("comte", 500));

        assertEquals("Fromage inconnu : comte", error.getMessage());
    }
}
