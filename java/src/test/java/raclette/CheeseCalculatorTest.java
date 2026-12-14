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
        List<Guest> guests = List.of(new Guest("Alice", Appetite.LIGHT, false));

        assertEquals(200, calculator.cheeseFor(guests));
    }

    @Test
    @DisplayName("additionne les portions de tous les convives")
    void addsUpEveryPortion() {
        List<Guest> guests = List.of(
                new Guest("Alice", Appetite.LIGHT, false),
                new Guest("Bob", Appetite.NORMAL, false),
                new Guest("Chloé", Appetite.HEARTY, false)
        );

        assertEquals(700, calculator.cheeseFor(guests));
    }

    @Test
    @DisplayName("n'arrondit pas un total déjà multiple de 100 g")
    void keepsAnExactHundred() {
        List<Guest> guests = List.of(
                new Guest("Alice", Appetite.NORMAL, false),
                new Guest("Bob", Appetite.HEARTY, false)
        );

        assertEquals(500, calculator.cheeseFor(guests));
    }
}
