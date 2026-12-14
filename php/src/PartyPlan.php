<?php

declare(strict_types=1);

namespace Raclette;

/** Le plan de la soirée : nombre de convives, liste de courses et prix du fromage. */
final readonly class PartyPlan
{
    public function __construct(
        public int $guestCount,
        public ShoppingList $shoppingList,
        public int $cheeseCostInCents,
    ) {
    }
}
