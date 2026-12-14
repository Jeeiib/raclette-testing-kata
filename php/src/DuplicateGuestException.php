<?php

declare(strict_types=1);

namespace Raclette;

final class DuplicateGuestException extends \RuntimeException
{
    public function __construct(string $name)
    {
        parent::__construct('Le convive ' . $name . ' est déjà inscrit');
    }
}
