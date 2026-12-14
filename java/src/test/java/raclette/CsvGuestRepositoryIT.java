package raclette;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Tests d'intégration : on utilise un vrai fichier, dans un dossier temporaire
 * créé (puis supprimé) par JUnit pour chaque test.
 */
class CsvGuestRepositoryIT {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("renvoie une liste vide quand le fichier n'existe pas encore")
    void emptyWhenTheFileDoesNotExist() {
        CsvGuestRepository repository = new CsvGuestRepository(tempDir.resolve("guests.csv"));

        assertEquals(List.of(), repository.findAll());
    }

    @Test
    @DisplayName("lit les convives d'un fichier existant")
    void readsAnExistingFile() throws IOException {
        // Arrange
        Path file = tempDir.resolve("guests.csv");
        Files.writeString(file, """
                name;appetite;vegetarian
                Alice;HEARTY;false
                Bob;LIGHT;true
                """);
        CsvGuestRepository repository = new CsvGuestRepository(file);

        // Act
        List<Guest> guests = repository.findAll();

        // Assert
        assertEquals(List.of(
                new Guest("Alice", Appetite.HEARTY, false),
                new Guest("Bob", Appetite.LIGHT, true)
        ), guests);
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("retrouve un convive après l'avoir enregistré")
    void findsASavedGuest() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("conserve l'ordre d'inscription de plusieurs convives")
    void keepsTheRegistrationOrder() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("écrit l'en-tête CSV en première ligne d'un nouveau fichier")
    void writesTheHeaderInANewFile() throws IOException {
        // À vous de jouer !
        fail("Test à écrire");
    }
}
