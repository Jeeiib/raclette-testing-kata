import type { Guest } from './Guest.js';

/** Stockage des convives. */
export interface GuestRepository {
  /** @returns les convives, dans l'ordre où ils ont été enregistrés. */
  findAll(): Guest[];

  save(guest: Guest): void;
}
