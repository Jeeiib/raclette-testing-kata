/** Appétit d'un convive : détermine sa portion de fromage. */
export type Appetite = 'LIGHT' | 'NORMAL' | 'HEARTY';

export const CHEESE_GRAMS_BY_APPETITE: Record<Appetite, number> = {
  LIGHT: 150,
  NORMAL: 200,
  HEARTY: 300,
};

export function parseAppetite(value: string): Appetite {
  if (value === 'LIGHT' || value === 'NORMAL' || value === 'HEARTY') {
    return value;
  }
  throw new Error(`Appétit inconnu : ${value}`);
}
