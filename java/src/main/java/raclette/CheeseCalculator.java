package raclette;

import java.util.List;

/** Calcule la quantité de fromage à acheter. */
public class CheeseCalculator {

    private static final int CUT_GRAMS = 100;

    /**
     * Somme des portions de chaque convive, arrondie à la centaine de grammes supérieure
     * (le fromager coupe par tranches de 100 g).
     */
    public int cheeseFor(List<Guest> guests) {
        int total = 0;
        for (Guest guest : guests) {
            total += guest.appetite().cheeseGrams();
        }
        return roundUpToCut(total);
    }

    private int roundUpToCut(int grams) {
        return (grams + CUT_GRAMS - 1) / CUT_GRAMS * CUT_GRAMS;
    }
}
