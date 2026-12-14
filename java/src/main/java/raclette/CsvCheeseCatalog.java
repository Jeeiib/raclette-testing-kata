package raclette;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Catalogue de prix lu depuis un fichier CSV :
 * <pre>
 * cheese;price_per_kg_cents
 * raclette-savoie;2490
 * </pre>
 */
public class CsvCheeseCatalog implements CheesePriceProvider {

    private final Path file;

    public CsvCheeseCatalog(Path file) {
        this.file = file;
    }

    @Override
    public int pricePerKgInCents(String cheese) {
        for (String line : readLines().stream().skip(1).toList()) {
            String[] columns = line.split(";");
            if (columns.length == 2 && columns[0].trim().equals(cheese)) {
                return Integer.parseInt(columns[1].trim());
            }
        }
        throw new UnknownCheeseException(cheese);
    }

    private List<String> readLines() {
        try {
            return Files.readAllLines(file);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
