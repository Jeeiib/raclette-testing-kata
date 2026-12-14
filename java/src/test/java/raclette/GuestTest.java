package raclette;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
    @DisplayName("refuse un nom vide")
    void rejectsAnEmptyName() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Guest("", Appetite.NORMAL, false));

        assertEquals("Un convive doit avoir un nom", error.getMessage());
    }

    @Test
    @DisplayName("refuse un nom composé uniquement d'espaces")
    void rejectsABlankName() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> new Guest("   ", Appetite.NORMAL, false));

        assertEquals("Un convive doit avoir un nom", error.getMessage());
    }
}
