<?php

declare(strict_types=1);

namespace Raclette;

/** Un convive de la soirée raclette. */
final readonly class Guest
{
    public function __construct(
        public string $name,
        public Appetite $appetite,
        public bool $vegetarian,
    ) {
        if (trim($name) === '') {
            throw new \InvalidArgumentException('Un convive doit avoir un nom');
        }
    }
}
