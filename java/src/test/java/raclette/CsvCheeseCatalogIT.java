package raclette;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

class CsvCheeseCatalogIT {

    @TempDir
    Path tempDir;

    private CsvCheeseCatalog catalog;

    @BeforeEach
    void createCatalogFile() throws IOException {
        Path file = tempDir.resolve("cheeses.csv");
        Files.writeString(file, """
                cheese;price_per_kg_cents
                raclette-savoie;2490
                raclette-valais;3290
                """);
        catalog = new CsvCheeseCatalog(file);
    }

    @Test
    @DisplayName("lit le prix d'un fromage du catalogue")
    void readsThePriceOfACheese() {
        assertEquals(3290, catalog.pricePerKgInCents("raclette-valais"));
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("signale un fromage absent du catalogue")
    void unknownCheese() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @Disabled("À écrire")
    @DisplayName("échoue quand le fichier du catalogue n'existe pas")
    void missingFile() {
        // À vous de jouer !
        fail("Test à écrire");
    }
}
