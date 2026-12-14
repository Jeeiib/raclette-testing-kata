<?php

declare(strict_types=1);

namespace Raclette\Tests\Unit;

use PHPUnit\Framework\Attributes\Test;
use PHPUnit\Framework\Attributes\TestDox;
use PHPUnit\Framework\TestCase;
use Raclette\Appetite;
use Raclette\CheesePriceProvider;
use Raclette\DuplicateGuestException;
use Raclette\Guest;
use Raclette\GuestRepository;
use Raclette\NoGuestsException;
use Raclette\PartyPlan;
use Raclette\RaclettePartyPlanner;
use Raclette\ShoppingList;

/**
 * Tests unitaires : le planificateur est isolé de ses dépendances (fichiers CSV)
 * grâce à des doublures de test.
 */
final class RaclettePartyPlannerTest extends TestCase
{
    private CheesePriceProvider $stubPrice2490;

    protected function setUp(): void
    {
        $this->stubPrice2490 = $this->createStub(CheesePriceProvider::class);
        $this->stubPrice2490->method('pricePerKgInCents')->willReturn(2490);
    }

    #[Test]
    #[TestDox("prépare le plan de la soirée à partir des convives inscrits")]
    public function plansTheParty(): void
    {
        // Arrange : un « fake » en mémoire remplace le fichier CSV
        $guests = new InMemoryGuestRepository(
            new Guest('Alice', Appetite::HEARTY, false),
            new Guest('Bob', Appetite::LIGHT, true),
            new Guest('Chloé', Appetite::NORMAL, false),
            new Guest('David', Appetite::NORMAL, true),
        );
        $planner = new RaclettePartyPlanner($guests, $this->stubPrice2490);

        // Act
        $plan = $planner->plan('raclette-savoie');

        // Assert
        self::assertEquals(new PartyPlan(4, new ShoppingList(900, 1000, 300, 1), 2241), $plan);
    }

    #[Test]
    #[TestDox("refuse de préparer une soirée sans convive")]
    public function noPartyWithoutGuests(): void
    {
        $planner = new RaclettePartyPlanner(new InMemoryGuestRepository(), $this->stubPrice2490);

        $this->expectException(NoGuestsException::class);

        $planner->plan('raclette-savoie');
    }

    #[Test]
    #[TestDox("enregistre un nouveau convive")]
    public function registersANewGuest(): void
    {
        // Arrange : une doublure de type « mock », dont on vérifie les appels
        $alice = new Guest('Alice', Appetite::HEARTY, false);
        $guestRepository = $this->createMock(GuestRepository::class);
        $guestRepository->method('findAll')->willReturn([]);
        $guestRepository->expects($this->once())->method('save')->with($alice);
        $planner = new RaclettePartyPlanner($guestRepository, $this->stubPrice2490);

        // Act (l'assertion est portée par expects() ci-dessus)
        $planner->registerGuest($alice);
    }

    #[Test]
    #[TestDox("refuse un convive déjà inscrit, sans tenir compte de la casse")]
    public function rejectsADuplicateGuest(): void
    {
        $guestRepository = $this->createMock(GuestRepository::class);
        $guestRepository->method('findAll')->willReturn([new Guest('Alice', Appetite::HEARTY, false)]);
        $guestRepository->expects($this->never())->method('save');
        $planner = new RaclettePartyPlanner($guestRepository, $this->stubPrice2490);

        $this->expectException(DuplicateGuestException::class);

        $planner->registerGuest(new Guest('alice', Appetite::LIGHT, true));
    }
}
