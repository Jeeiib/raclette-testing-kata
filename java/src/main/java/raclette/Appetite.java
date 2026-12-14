package raclette;

/** Appétit d'un convive : détermine sa portion de fromage. */
public enum Appetite {
    LIGHT(150),
    NORMAL(200),
    HEARTY(300);

    private final int cheeseGrams;

    Appetite(int cheeseGrams) {
        this.cheeseGrams = cheeseGrams;
    }

    public int cheeseGrams() {
        return cheeseGrams;
    }
}
