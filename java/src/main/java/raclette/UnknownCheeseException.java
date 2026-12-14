package raclette;

public class UnknownCheeseException extends RuntimeException {

    public UnknownCheeseException(String cheese) {
        super("Fromage inconnu : " + cheese);
    }
}
