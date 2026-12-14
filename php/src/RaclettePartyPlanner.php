<?php

declare(strict_types=1);

namespace Raclette;

/** Organise la soirée : inscrit les convives et prépare le plan. */
final class RaclettePartyPlanner
{
    private ShoppingListBuilder $shoppingListBuilder;
    private PriceCalculator $priceCalculator;

    public function __construct(
        private readonly GuestRepository $guestRepository,
        CheesePriceProvider $priceProvider,
    ) {
        $this->shoppingListBuilder = new ShoppingListBuilder();
        $this->priceCalculator = new PriceCalculator($priceProvider);
    }

    /** Inscrit un convive. Deux convives ne peuvent pas avoir le même nom (sans tenir compte de la casse). */
    public function registerGuest(Guest $guest): void
    {
        foreach ($this->guestRepository->findAll() as $existing) {
            if (mb_strtolower($existing->name) === mb_strtolower($guest->name)) {
                throw new DuplicateGuestException($guest->name);
            }
        }
        $this->guestRepository->save($guest);
    }

    /** Prépare le plan de la soirée avec le fromage choisi. */
    public function plan(string $cheese): PartyPlan
    {
        $guests = $this->guestRepository->findAll();
        if ($guests === []) {
            throw new NoGuestsException();
        }
        $shoppingList = $this->shoppingListBuilder->build($guests);
        $cheeseCost = $this->priceCalculator->cheeseCost($cheese, $shoppingList->cheeseGrams);

        return new PartyPlan(count($guests), $shoppingList, $cheeseCost);
    }
}
