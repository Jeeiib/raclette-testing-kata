package raclette;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

class ShoppingListBuilderTest {

    private final ShoppingListBuilder builder = new ShoppingListBuilder();

    @Test
    @DisplayName("prépare les courses pour une tablée de 4 convives")
    void shoppingListForATableOfFour() {
        // Arrange
        List<Guest> guests = List.of(
                new Guest("Alice", Appetite.NORMAL, false),
                new Guest("Bob", Appetite.NORMAL, true),
                new Guest("Chloé", Appetite.LIGHT, false),
                new Guest("David", Appetite.HEARTY, false)
        );

        // Act
        ShoppingList list = builder.build(guests);

        // Assert
        assertEquals(new ShoppingList(900, 1000, 450, 1), list);
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("prévoit 250 g de pommes de terre par convive")
    void potatoesForEveryGuest() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("ne prévoit pas de charcuterie pour les végétariens")
    void noCharcuterieForVegetarians() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("prévoit un bocal de cornichons même pour un convive seul")
    void oneJarForASingleGuest() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("prévoit un bocal de cornichons de plus dès le 5e convive")
    void anExtraJarFromTheFifthGuest() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("prévoit une liste vide quand il n'y a aucun convive")
    void emptyListWithoutGuests() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    private static List<Guest> guests(int count) {
        return IntStream.rangeClosed(1, count)
                .mapToObj(i -> new Guest("Convive " + i, Appetite.NORMAL, false))
                .toList();
    }
}
