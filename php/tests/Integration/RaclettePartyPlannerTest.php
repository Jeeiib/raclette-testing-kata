<?php

declare(strict_types=1);

namespace Raclette\Tests\Integration;

use PHPUnit\Framework\Attributes\Test;
use PHPUnit\Framework\Attributes\TestDox;
use PHPUnit\Framework\TestCase;
use Raclette\Appetite;
use Raclette\CsvCheeseCatalog;
use Raclette\CsvGuestRepository;
use Raclette\DuplicateGuestException;
use Raclette\Guest;
use Raclette\PartyPlan;
use Raclette\RaclettePartyPlanner;
use Raclette\ShoppingList;

/**
 * Tests d'intégration : le planificateur est branché sur les vraies implémentations
 * (fichiers CSV), sans aucune doublure de test.
 */
final class RaclettePartyPlannerTest extends TestCase
{
    use TemporaryDirectory {
        setUp as createTemporaryDirectory;
    }

    private string $guestsFile;
    private CsvCheeseCatalog $catalog;

    protected function setUp(): void
    {
        $this->createTemporaryDirectory();
        $this->guestsFile = $this->tempDir . '/guests.csv';
        $cheesesFile = $this->tempDir . '/cheeses.csv';
        file_put_contents($cheesesFile, "cheese;price_per_kg_cents\nraclette-savoie;2490\nraclette-valais;3290\n");
        $this->catalog = new CsvCheeseCatalog($cheesesFile);
    }

    #[Test]
    #[TestDox("prépare le plan de la soirée à partir des fichiers CSV")]
    public function plansThePartyFromCsvFiles(): void
    {
        // Arrange
        file_put_contents(
            $this->guestsFile,
            "name;appetite;vegetarian\nAlice;HEARTY;false\nBob;LIGHT;true\nChloé;NORMAL;false\nDavid;NORMAL;true\n",
        );
        $planner = new RaclettePartyPlanner(new CsvGuestRepository($this->guestsFile), $this->catalog);

        // Act
        $plan = $planner->plan('raclette-valais');

        // Assert
        self::assertEquals(new PartyPlan(4, new ShoppingList(900, 1000, 300, 1), 2961), $plan);
    }

    #[Test]
    #[TestDox("inscrit des convives puis prépare le plan de la soirée")]
    public function registersGuestsThenPlansTheParty(): void
    {
        $planner = new RaclettePartyPlanner(new CsvGuestRepository($this->guestsFile), $this->catalog);

        $planner->registerGuest(new Guest('Alice', Appetite::HEARTY, false));
        $planner->registerGuest(new Guest('Bob', Appetite::LIGHT, true));
        $planner->registerGuest(new Guest('Chloé', Appetite::NORMAL, false));
        $plan = $planner->plan('raclette-savoie');

        self::assertEquals(new PartyPlan(3, new ShoppingList(700, 750, 300, 1), 1743), $plan);
    }

    #[Test]
    #[TestDox("refuse un convive déjà inscrit dans le fichier")]
    public function rejectsAGuestAlreadyInTheFile(): void
    {
        $planner = new RaclettePartyPlanner(new CsvGuestRepository($this->guestsFile), $this->catalog);
        $planner->registerGuest(new Guest('Alice', Appetite::HEARTY, false));

        $this->expectException(DuplicateGuestException::class);

        $planner->registerGuest(new Guest('alice', Appetite::LIGHT, true));
    }
}
