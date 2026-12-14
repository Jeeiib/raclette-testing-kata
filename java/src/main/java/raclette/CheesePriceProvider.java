package raclette;

/** Fournit le prix d'un fromage. */
public interface CheesePriceProvider {

    /**
     * @return le prix au kilo, en centimes
     * @throws UnknownCheeseException si le fromage n'est pas référencé
     */
    int pricePerKgInCents(String cheese);
}
