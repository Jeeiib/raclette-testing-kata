<?php

declare(strict_types=1);

namespace Raclette;

/**
 * Catalogue de prix lu depuis un fichier CSV :
 *
 *     cheese;price_per_kg_cents
 *     raclette-savoie;2490
 */
final class CsvCheeseCatalog implements CheesePriceProvider
{
    public function __construct(private readonly string $filePath)
    {
    }

    public function pricePerKgInCents(string $cheese): int
    {
        if (!is_readable($this->filePath)) {
            throw new \RuntimeException('Catalogue introuvable : ' . $this->filePath);
        }
        $lines = file($this->filePath, FILE_IGNORE_NEW_LINES | FILE_SKIP_EMPTY_LINES);

        foreach (array_slice($lines, 1) as $line) {
            $columns = explode(';', $line);
            if (count($columns) === 2 && trim($columns[0]) === $cheese) {
                return (int) trim($columns[1]);
            }
        }

        throw new UnknownCheeseException($cheese);
    }
}
