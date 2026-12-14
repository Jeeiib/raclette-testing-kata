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

  it('arrondit le prix au centime le plus proche', () => {
    // 150 g × 24,90 €/kg = 3,735 € → 3,74 €
    expect(calculator.cheeseCost('raclette-savoie', 150)).toBe(374);
  });

  it("n'applique pas de remise en dessous de 2 kg", () => {
    expect(calculator.cheeseCost('raclette-savoie', 1900)).toBe(4731);
  });

  it('applique 10 % de remise à partir de 2 kg', () => {
    // 49,80 € - 4,98 €
    expect(calculator.cheeseCost('raclette-savoie', 2000)).toBe(4482);
  });

  it('arrondit la remise au centime inférieur', () => {
    // 52,29 € - 5,22 € (5,229 € arrondi au centime inférieur)
    expect(calculator.cheeseCost('raclette-savoie', 2100)).toBe(4707);
  });

  it('refuse une quantité négative', () => {
    expect(() => calculator.cheeseCost('raclette-savoie', -100)).toThrow(RangeError);
  });

  it("laisse remonter l'erreur quand le fromage est inconnu", () => {
    const unknownCheeseStub: CheesePriceProvider = {
      pricePerKgInCents: (cheese) => {
        throw new UnknownCheeseError(cheese);
      },
    };
    const calculatorWithoutCheese = new PriceCalculator(unknownCheeseStub);

    expect(() => calculatorWithoutCheese.cheeseCost('emmental', 1000)).toThrow(UnknownCheeseError);
  });
});
