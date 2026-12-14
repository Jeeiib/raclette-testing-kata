<?php

declare(strict_types=1);

namespace Raclette\Tests\Unit;

use PHPUnit\Framework\Attributes\Test;
use PHPUnit\Framework\Attributes\TestDox;
use PHPUnit\Framework\TestCase;
use Raclette\Appetite;
use Raclette\CheeseCalculator;
use Raclette\Guest;

final class CheeseCalculatorTest extends TestCase
{
    private CheeseCalculator $calculator;

    protected function setUp(): void
    {
        $this->calculator = new CheeseCalculator();
    }

    #[Test]
    #[TestDox("prévoit 200 g de fromage pour un convive à l'appétit normal")]
    public function normalGuestEats200Grams(): void
    {
        // Arrange
        $guests = [new Guest('Alice', Appetite::NORMAL, false)];

        // Act
        $grams = $this->calculator->cheeseFor($guests);

        // Assert
        self::assertSame(200, $grams);
    }

    #[Test]
    #[TestDox("ne prévoit pas de fromage quand il n'y a aucun convive")]
    public function noGuestNoCheese(): void
    {
        self::assertSame(0, $this->calculator->cheeseFor([]));
    }

    #[Test]
    #[TestDox("arrondit à la centaine de grammes supérieure")]
    public function roundsUpToTheNextHundredGrams(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    #[Test]
    #[TestDox("additionne les portions de tous les convives")]
    public function addsUpEveryPortion(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    #[Test]
    #[TestDox("n'arrondit pas un total déjà multiple de 100 g")]
    public function keepsAnExactHundred(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }
}
