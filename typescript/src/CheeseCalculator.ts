import { CHEESE_GRAMS_BY_APPETITE } from './Appetite.js';
import type { Guest } from './Guest.js';

const CUT_GRAMS = 100;

/** Calcule la quantité de fromage à acheter. */
export class CheeseCalculator {
  /**
   * Somme des portions de chaque convive, arrondie à la centaine de grammes supérieure
   * (le fromager coupe par tranches de 100 g).
   */
  cheeseFor(guests: Guest[]): number {
    const total = guests.reduce((sum, guest) => sum + CHEESE_GRAMS_BY_APPETITE[guest.appetite], 0);
    return Math.ceil(total / CUT_GRAMS) * CUT_GRAMS;
  }
}
