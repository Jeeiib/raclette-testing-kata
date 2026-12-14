import { readFileSync } from 'node:fs';
import type { CheesePriceProvider } from './CheesePriceProvider.js';
import { UnknownCheeseError } from './errors.js';

/**
 * Catalogue de prix lu depuis un fichier CSV :
 *
 * ```
 * cheese;price_per_kg_cents
 * raclette-savoie;2490
 * ```
 */
export class CsvCheeseCatalog implements CheesePriceProvider {
  constructor(private readonly filePath: string) {}

  pricePerKgInCents(cheese: string): number {
    const lines = readFileSync(this.filePath, 'utf8').split('\n').slice(1);
    for (const line of lines) {
      const [name, price] = line.split(';');
      if (price !== undefined && name.trim() === cheese) {
        return Number.parseInt(price.trim(), 10);
      }
    }
    throw new UnknownCheeseError(cheese);
  }
}
