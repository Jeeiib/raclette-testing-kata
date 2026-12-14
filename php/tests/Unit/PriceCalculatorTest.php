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
        // 150 g × 24,90 €/kg = 3,735 € → 3,74 €
        self::assertSame(374, $this->calculator->cheeseCost('raclette-savoie', 150));
    }

    #[Test]
    #[TestDox("n'applique pas de remise en dessous de 2 kg")]
    public function noDiscountBelowTwoKilos(): void
    {
        self::assertSame(4731, $this->calculator->cheeseCost('raclette-savoie', 1900));
    }

    #[Test]
    #[TestDox("applique 10 % de remise à partir de 2 kg")]
    public function tenPercentDiscountFromTwoKilos(): void
    {
        // 49,80 € - 4,98 €
        self::assertSame(4482, $this->calculator->cheeseCost('raclette-savoie', 2000));
    }

    #[Test]
    #[TestDox("arrondit la remise au centime inférieur")]
    public function discountIsRoundedDown(): void
    {
        // 52,29 € - 5,22 € (5,229 € arrondi au centime inférieur)
        self::assertSame(4707, $this->calculator->cheeseCost('raclette-savoie', 2100));
    }

    #[Test]
    #[TestDox("refuse une quantité négative")]
    public function rejectsANegativeQuantity(): void
    {
        $this->expectException(\InvalidArgumentException::class);

        $this->calculator->cheeseCost('raclette-savoie', -100);
    }

    #[Test]
    #[TestDox("laisse remonter l'erreur quand le fromage est inconnu")]
    public function unknownCheese(): void
    {
        $unknownCheeseStub = $this->createStub(CheesePriceProvider::class);
        $unknownCheeseStub->method('pricePerKgInCents')->willThrowException(new UnknownCheeseException('emmental'));
        $calculator = new PriceCalculator($unknownCheeseStub);

        $this->expectException(UnknownCheeseException::class);

        $calculator->cheeseCost('emmental', 1000);
    }
}
