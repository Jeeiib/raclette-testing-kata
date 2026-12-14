<?php

declare(strict_types=1);

namespace Raclette\Tests\Unit;

use Raclette\Guest;
use Raclette\GuestRepository;

/**
 * Doublure de test de type « fake » : une vraie implémentation, simplifiée, qui garde
 * les convives en mémoire au lieu de les écrire dans un fichier.
 */
final class InMemoryGuestRepository implements GuestRepository
{
    /** @var list<Guest> */
    private array $guests;

    public function __construct(Guest ...$guests)
    {
        $this->guests = array_values($guests);
    }

    public function findAll(): array
    {
        return $this->guests;
    }

    public function save(Guest $guest): void
    {
        $this->guests[] = $guest;
    }
}
