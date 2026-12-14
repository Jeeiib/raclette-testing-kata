package raclette;

public class DuplicateGuestException extends RuntimeException {

    public DuplicateGuestException(String name) {
        super("Le convive " + name + " est déjà inscrit");
    }
}
