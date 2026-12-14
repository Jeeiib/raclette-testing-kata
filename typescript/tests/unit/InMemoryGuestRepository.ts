import type { Guest } from '../../src/Guest.js';
import type { GuestRepository } from '../../src/GuestRepository.js';

/**
 * Doublure de test de type « fake » : une vraie implémentation, simplifiée, qui garde
 * les convives en mémoire au lieu de les écrire dans un fichier.
 */
export class InMemoryGuestRepository implements GuestRepository {
  private readonly guests: Guest[];

  constructor(...guests: Guest[]) {
    this.guests = [...guests];
  }

  findAll(): Guest[] {
    return [...this.guests];
  }

  save(guest: Guest): void {
    this.guests.push(guest);
  }
}
