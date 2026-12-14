<?php

declare(strict_types=1);

namespace Raclette;

/** Stockage des convives. */
interface GuestRepository
{
    /** @return list<Guest> les convives, dans l'ordre où ils ont été enregistrés */
    public function findAll(): array;

    public function save(Guest $guest): void;
}
