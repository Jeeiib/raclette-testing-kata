<?php

declare(strict_types=1);

namespace Raclette;

final class NoGuestsException extends \RuntimeException
{
    public function __construct()
    {
        parent::__construct('Pas de raclette sans convives !');
    }
}
