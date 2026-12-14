import type { CheesePriceProvider } from './CheesePriceProvider.js';
import { DuplicateGuestError, NoGuestsError } from './errors.js';
import type { Guest } from './Guest.js';
import type { GuestRepository } from './GuestRepository.js';
import type { PartyPlan } from './PartyPlan.js';
import { PriceCalculator } from './PriceCalculator.js';
import { ShoppingListBuilder } from './ShoppingListBuilder.js';

/** Organise la soirée : inscrit les convives et prépare le plan. */
export class RaclettePartyPlanner {
  private readonly shoppingListBuilder = new ShoppingListBuilder();
  private readonly priceCalculator: PriceCalculator;

  constructor(
    private readonly guestRepository: GuestRepository,
    priceProvider: CheesePriceProvider,
  ) {
    this.priceCalculator = new PriceCalculator(priceProvider);
  }

  /** Inscrit un convive. Deux convives ne peuvent pas avoir le même nom (sans tenir compte de la casse). */
  registerGuest(guest: Guest): void {
    const alreadyRegistered = this.guestRepository
      .findAll()
      .some((existing) => existing.name.toLowerCase() === guest.name.toLowerCase());
    if (alreadyRegistered) {
      throw new DuplicateGuestError(guest.name);
    }
    this.guestRepository.save(guest);
  }

  /** Prépare le plan de la soirée avec le fromage choisi. */
  plan(cheese: string): PartyPlan {
    const guests = this.guestRepository.findAll();
    if (guests.length === 0) {
      throw new NoGuestsError();
    }
    const shoppingList = this.shoppingListBuilder.build(guests);
    const cheeseCostInCents = this.priceCalculator.cheeseCost(cheese, shoppingList.cheeseGrams);
    return { guestCount: guests.length, shoppingList, cheeseCostInCents };
  }
}
