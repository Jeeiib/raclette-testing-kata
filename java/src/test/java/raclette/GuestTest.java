package raclette;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

class GuestTest {

    @Test
    @DisplayName("crée un convive avec son nom, son appétit et son régime")
    void createsAGuest() {
        // Arrange + Act
        Guest guest = new Guest("Alice", Appetite.HEARTY, true);

        // Assert
        assertAll(
                () -> assertEquals("Alice", guest.name()),
                () -> assertEquals(Appetite.HEARTY, guest.appetite()),
                () -> assertTrue(guest.vegetarian())
        );
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("refuse un nom vide")
    void rejectsAnEmptyName() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("refuse un nom composé uniquement d'espaces")
    void rejectsABlankName() {
        // À vous de jouer !
        fail("Test à écrire");
    }
}
