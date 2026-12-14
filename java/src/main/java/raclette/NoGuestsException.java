package raclette;

public class NoGuestsException extends RuntimeException {

    public NoGuestsException() {
        super("Pas de raclette sans convives !");
    }
}
