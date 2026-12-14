import { describe, expect, it } from 'vitest';
import { Guest } from '../../src/Guest.js';
import { ShoppingListBuilder } from '../../src/ShoppingListBuilder.js';

function guests(count: number): Guest[] {
  return Array.from({ length: count }, (_, i) => new Guest(`Convive ${i + 1}`, 'NORMAL', false));
}

describe('ShoppingListBuilder', () => {
  const builder = new ShoppingListBuilder();

  it('prépare les courses pour une tablée de 4 convives', () => {
    // Arrange
    const table = [
      new Guest('Alice', 'NORMAL', false),
      new Guest('Bob', 'NORMAL', true),
      new Guest('Chloé', 'LIGHT', false),
      new Guest('David', 'HEARTY', false),
    ];

    // Act
    const list = builder.build(table);

    // Assert
    expect(list).toEqual({ cheeseGrams: 900, potatoGrams: 1000, charcuterieGrams: 450, pickleJars: 1 });
  });

  it('prévoit 250 g de pommes de terre par convive', () => {
    expect(builder.build(guests(3)).potatoGrams).toBe(750);
  });

  it('ne prévoit pas de charcuterie pour les végétariens', () => {
    const table = [
      new Guest('Alice', 'NORMAL', false),
      new Guest('Bob', 'NORMAL', true),
      new Guest('Chloé', 'NORMAL', false),
    ];

    expect(builder.build(table).charcuterieGrams).toBe(300);
  });

  it('prévoit un bocal de cornichons même pour un convive seul', () => {
    expect(builder.build(guests(1)).pickleJars).toBe(1);
  });

  it('prévoit un bocal de cornichons de plus dès le 5e convive', () => {
    expect(builder.build(guests(5)).pickleJars).toBe(2);
  });

  it("prévoit une liste vide quand il n'y a aucun convive", () => {
    expect(builder.build([])).toEqual({ cheeseGrams: 0, potatoGrams: 0, charcuterieGrams: 0, pickleJars: 0 });
  });
});
