package raclette;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Stocke les convives dans un fichier CSV séparé par des points-virgules :
 * <pre>
 * name;appetite;vegetarian
 * Alice;HEARTY;false
 * </pre>
 */
public class CsvGuestRepository implements GuestRepository {

    static final String HEADER = "name;appetite;vegetarian";

    private final Path file;

    public CsvGuestRepository(Path file) {
        this.file = file;
    }

    @Override
    public List<Guest> findAll() {
        if (!Files.exists(file)) {
            return List.of();
        }
        List<Guest> guests = new ArrayList<>();
        for (String line : readLines().stream().skip(1).toList()) {
            if (!line.isBlank()) {
                guests.add(parse(line));
            }
        }
        return guests;
    }

    @Override
    public void save(Guest guest) {
        String line = guest.name() + ";" + guest.appetite() + ";" + guest.vegetarian() + "\n";
        try {
            if (!Files.exists(file)) {
                Files.writeString(file, HEADER + "\n");
            }
            Files.writeString(file, line, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private List<String> readLines() {
        try {
            return Files.readAllLines(file);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static Guest parse(String line) {
        String[] columns = line.split(";");
        return new Guest(columns[0], Appetite.valueOf(columns[1]), Boolean.parseBoolean(columns[2]));
    }
}
