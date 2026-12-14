<?php

declare(strict_types=1);

namespace Raclette;

/** Appétit d'un convive : détermine sa portion de fromage. */
enum Appetite: string
{
    case LIGHT = 'LIGHT';
    case NORMAL = 'NORMAL';
    case HEARTY = 'HEARTY';

    public function cheeseGrams(): int
    {
        return match ($this) {
            self::LIGHT => 150,
            self::NORMAL => 200,
            self::HEARTY => 300,
        };
    }
}
