package raclette;

/** Le plan de la soirée : nombre de convives, liste de courses et prix du fromage. */
public record PartyPlan(int guestCount, ShoppingList shoppingList, int cheeseCostInCents) {
}
