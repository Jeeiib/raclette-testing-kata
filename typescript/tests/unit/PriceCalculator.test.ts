import { describe, expect, it } from 'vitest';
import type { CheesePriceProvider } from '../../src/CheesePriceProvider.js';
import { UnknownCheeseError } from '../../src/errors.js';
import { PriceCalculator } from '../../src/PriceCalculator.js';

/**
 * Doublure de test de type « stub » : elle renvoie toujours le même prix,
 * sans lire de fichier.
 */
const stubPrice2490: CheesePriceProvider = { pricePerKgInCents: () => 2490 };

describe('PriceCalculator', () => {
  const calculator = new PriceCalculator(stubPrice2490);

  it("calcule le prix d'un kilo de fromage", () => {
    // Act
    const cost = calculator.cheeseCost('raclette-savoie', 1000);

    // Assert
    expect(cost).toBe(2490);
  });

  it.todo('arrondit le prix au centime le plus proche');

  it.todo("n'applique pas de remise en dessous de 2 kg");

  it.todo('applique 10 % de remise à partir de 2 kg');

  it.todo('arrondit la remise au centime inférieur');

  it.todo('refuse une quantité négative');

  it.todo("laisse remonter l'erreur quand le fromage est inconnu");
});
