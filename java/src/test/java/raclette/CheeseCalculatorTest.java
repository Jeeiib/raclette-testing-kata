package raclette;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CheeseCalculatorTest {

    private final CheeseCalculator calculator = new CheeseCalculator();

    @Test
    @DisplayName("prévoit 200 g de fromage pour un convive à l'appétit normal")
    void normalGuestEats200Grams() {
        // Arrange
        List<Guest> guests = List.of(new Guest("Alice", Appetite.NORMAL, false));

        // Act
        int grams = calculator.cheeseFor(guests);

        // Assert
        assertEquals(200, grams);
    }

    @Test
    @DisplayName("ne prévoit pas de fromage quand il n'y a aucun convive")
    void noGuestNoCheese() {
        assertEquals(0, calculator.cheeseFor(List.of()));
    }

    @Test
    @DisplayName("arrondit à la centaine de grammes supérieure")
    void roundsUpToTheNextHundredGrams() {
        // 150 g -> 200 g (ni tronqué à 100 g, ni laissé à 150 g)
        List<Guest> guests = List.of(new Guest("Alice", Appetite.LIGHT, false));

        assertEquals(200, calculator.cheeseFor(guests));
    }

    @Test
    @DisplayName("additionne les portions de tous les convives")
    void addsUpEveryPortion() {
        // 200 g + 300 g = 500 g, déjà rond : seul le cumul est testé
        List<Guest> guests = List.of(
                new Guest("Alice", Appetite.NORMAL, false),
                new Guest("Bob", Appetite.HEARTY, false)
        );

        assertEquals(500, calculator.cheeseFor(guests));
    }

    @Test
    @DisplayName("n'arrondit pas un total déjà multiple de 100 g")
    void keepsAnExactHundred() {
        // 300 g reste 300 g : l'arrondi ne doit pas ajouter une tranche de trop
        List<Guest> guests = List.of(new Guest("Alice", Appetite.HEARTY, false));

        assertEquals(300, calculator.cheeseFor(guests));
    }
}
