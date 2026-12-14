<?php

declare(strict_types=1);

namespace Raclette\Tests\Unit;

use PHPUnit\Framework\Attributes\Test;
use PHPUnit\Framework\Attributes\TestDox;
use PHPUnit\Framework\TestCase;
use Raclette\Appetite;
use Raclette\Guest;
use Raclette\ShoppingList;
use Raclette\ShoppingListBuilder;

final class ShoppingListBuilderTest extends TestCase
{
    private ShoppingListBuilder $builder;

    protected function setUp(): void
    {
        $this->builder = new ShoppingListBuilder();
    }

    #[Test]
    #[TestDox("prépare les courses pour une tablée de 4 convives")]
    public function shoppingListForATableOfFour(): void
    {
        // Arrange
        $guests = [
            new Guest('Alice', Appetite::NORMAL, false),
            new Guest('Bob', Appetite::NORMAL, true),
            new Guest('Chloé', Appetite::LIGHT, false),
            new Guest('David', Appetite::HEARTY, false),
        ];

        // Act
        $list = $this->builder->build($guests);

        // Assert
        self::assertEquals(new ShoppingList(900, 1000, 450, 1), $list);
    }

    #[Test]
    #[TestDox("prévoit 250 g de pommes de terre par convive")]
    public function potatoesForEveryGuest(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    #[Test]
    #[TestDox("ne prévoit pas de charcuterie pour les végétariens")]
    public function noCharcuterieForVegetarians(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    #[Test]
    #[TestDox("prévoit un bocal de cornichons même pour un convive seul")]
    public function oneJarForASingleGuest(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    #[Test]
    #[TestDox("prévoit un bocal de cornichons de plus dès le 5e convive")]
    public function anExtraJarFromTheFifthGuest(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    #[Test]
    #[TestDox("prévoit une liste vide quand il n'y a aucun convive")]
    public function emptyListWithoutGuests(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    /** @return list<Guest> */
    private static function guests(int $count): array
    {
        return array_map(fn (int $i) => new Guest("Convive $i", Appetite::NORMAL, false), range(1, $count));
    }
}
