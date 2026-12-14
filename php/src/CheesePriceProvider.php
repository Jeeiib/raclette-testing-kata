<?php

declare(strict_types=1);

namespace Raclette;

/** Fournit le prix d'un fromage. */
interface CheesePriceProvider
{
    /**
     * @return int le prix au kilo, en centimes
     * @throws UnknownCheeseException si le fromage n'est pas référencé
     */
    public function pricePerKgInCents(string $cheese): int;
}
