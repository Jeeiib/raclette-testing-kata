<?php

declare(strict_types=1);

namespace Raclette;

final class UnknownCheeseException extends \RuntimeException
{
    public function __construct(string $cheese)
    {
        parent::__construct('Fromage inconnu : ' . $cheese);
    }
}
