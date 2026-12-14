import { describe, expect, it } from 'vitest';
import { CheeseCalculator } from '../../src/CheeseCalculator.js';
import { Guest } from '../../src/Guest.js';

describe('CheeseCalculator', () => {
  const calculator = new CheeseCalculator();

  it("prévoit 200 g de fromage pour un convive à l'appétit normal", () => {
    // Arrange
    const guests = [new Guest('Alice', 'NORMAL', false)];

    // Act
    const grams = calculator.cheeseFor(guests);

    // Assert
    expect(grams).toBe(200);
  });

  it("ne prévoit pas de fromage quand il n'y a aucun convive", () => {
    expect(calculator.cheeseFor([])).toBe(0);
  });

  it.todo('arrondit à la centaine de grammes supérieure');

  it.todo('additionne les portions de tous les convives');

  it.todo("n'arrondit pas un total déjà multiple de 100 g");
});
