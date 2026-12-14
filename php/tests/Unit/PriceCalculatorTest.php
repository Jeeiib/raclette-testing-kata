<?php

declare(strict_types=1);

namespace Raclette\Tests\Unit;

use PHPUnit\Framework\Attributes\Test;
use PHPUnit\Framework\Attributes\TestDox;
use PHPUnit\Framework\TestCase;
use Raclette\CheesePriceProvider;
use Raclette\PriceCalculator;
use Raclette\UnknownCheeseException;

final class PriceCalculatorTest extends TestCase
{
    private PriceCalculator $calculator;

    protected function setUp(): void
    {
        // Doublure de test de type « stub » : elle renvoie toujours le même prix, sans lire de fichier.
        $stubPrice2490 = $this->createStub(CheesePriceProvider::class);
        $stubPrice2490->method('pricePerKgInCents')->willReturn(2490);

        $this->calculator = new PriceCalculator($stubPrice2490);
    }

    #[Test]
    #[TestDox("calcule le prix d'un kilo de fromage")]
    public function priceOfOneKilo(): void
    {
        // Act
        $cost = $this->calculator->cheeseCost('raclette-savoie', 1000);

        // Assert
        self::assertSame(2490, $cost);
    }

    #[Test]
    #[TestDox("arrondit le prix au centime le plus proche")]
    public function roundsToTheNearestCent(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    #[Test]
    #[TestDox("n'applique pas de remise en dessous de 2 kg")]
    public function noDiscountBelowTwoKilos(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    #[Test]
    #[TestDox("applique 10 % de remise à partir de 2 kg")]
    public function tenPercentDiscountFromTwoKilos(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    #[Test]
    #[TestDox("arrondit la remise au centime inférieur")]
    public function discountIsRoundedDown(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    #[Test]
    #[TestDox("refuse une quantité négative")]
    public function rejectsANegativeQuantity(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    #[Test]
    #[TestDox("laisse remonter l'erreur quand le fromage est inconnu")]
    public function unknownCheese(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }
}
