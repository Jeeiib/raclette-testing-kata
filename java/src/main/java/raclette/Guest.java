package raclette;

/** Un convive de la soirée raclette. */
public record Guest(String name, Appetite appetite, boolean vegetarian) {

    public Guest {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Un convive doit avoir un nom");
        }
        if (appetite == null) {
            throw new IllegalArgumentException("Un convive doit avoir un appétit");
        }
    }
}
