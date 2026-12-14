<?php

declare(strict_types=1);

namespace Raclette;

/** Calcule la quantité de fromage à acheter. */
final class CheeseCalculator
{
    private const CUT_GRAMS = 100;

    /**
     * Somme des portions de chaque convive, arrondie à la centaine de grammes supérieure
     * (le fromager coupe par tranches de 100 g).
     *
     * @param list<Guest> $guests
     */
    public function cheeseFor(array $guests): int
    {
        $total = 0;
        foreach ($guests as $guest) {
            $total += $guest->appetite->cheeseGrams();
        }

        return intdiv($total + self::CUT_GRAMS - 1, self::CUT_GRAMS) * self::CUT_GRAMS;
    }
}
