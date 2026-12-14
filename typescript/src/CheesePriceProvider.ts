/** Fournit le prix d'un fromage. */
export interface CheesePriceProvider {
  /**
   * @returns le prix au kilo, en centimes
   * @throws UnknownCheeseError si le fromage n'est pas référencé
   */
  pricePerKgInCents(cheese: string): number;
}
