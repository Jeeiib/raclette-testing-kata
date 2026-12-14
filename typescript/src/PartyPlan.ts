import type { ShoppingList } from './ShoppingList.js';

/** Le plan de la soirée : nombre de convives, liste de courses et prix du fromage. */
export interface PartyPlan {
  guestCount: number;
  shoppingList: ShoppingList;
  cheeseCostInCents: number;
}
