<?php

declare(strict_types=1);

namespace Raclette;

/** La liste de courses de la soirée. */
final readonly class ShoppingList
{
    public function __construct(
        public int $cheeseGrams,
        public int $potatoGrams,
        public int $charcuterieGrams,
        public int $pickleJars,
    ) {
    }
}
