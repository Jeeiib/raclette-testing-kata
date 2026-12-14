import type { Appetite } from './Appetite.js';

/** Un convive de la soirée raclette. */
export class Guest {
  readonly name: string;
  readonly appetite: Appetite;
  readonly vegetarian: boolean;

  constructor(name: string, appetite: Appetite, vegetarian: boolean) {
    if (name.trim() === '') {
      throw new Error('Un convive doit avoir un nom');
    }
    this.name = name;
    this.appetite = appetite;
    this.vegetarian = vegetarian;
  }
}
