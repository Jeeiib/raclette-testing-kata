package raclette;

import java.util.List;

/** Organise la soirée : inscrit les convives et prépare le plan. */
public class RaclettePartyPlanner {

    private final GuestRepository guestRepository;
    private final ShoppingListBuilder shoppingListBuilder = new ShoppingListBuilder();
    private final PriceCalculator priceCalculator;

    public RaclettePartyPlanner(GuestRepository guestRepository, CheesePriceProvider priceProvider) {
        this.guestRepository = guestRepository;
        this.priceCalculator = new PriceCalculator(priceProvider);
    }

    /** Inscrit un convive. Deux convives ne peuvent pas avoir le même nom (sans tenir compte de la casse). */
    public void registerGuest(Guest guest) {
        boolean alreadyRegistered = guestRepository.findAll().stream()
                .anyMatch(existing -> existing.name().equalsIgnoreCase(guest.name()));
        if (alreadyRegistered) {
            throw new DuplicateGuestException(guest.name());
        }
        guestRepository.save(guest);
    }

    /** Prépare le plan de la soirée avec le fromage choisi. */
    public PartyPlan plan(String cheese) {
        List<Guest> guests = guestRepository.findAll();
        if (guests.isEmpty()) {
            throw new NoGuestsException();
        }
        ShoppingList shoppingList = shoppingListBuilder.build(guests);
        int cheeseCost = priceCalculator.cheeseCost(cheese, shoppingList.cheeseGrams());
        return new PartyPlan(guests.size(), shoppingList, cheeseCost);
    }
}
