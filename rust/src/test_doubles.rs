//! Doublures de test partagées par les tests unitaires.

#![allow(dead_code)]

use std::cell::RefCell;

use crate::{CheesePriceProvider, Guest, GuestRepository, RacletteError};

/// « Stub » : renvoie toujours le même prix au kilo.
pub struct StubPrice(pub i32);

impl CheesePriceProvider for StubPrice {
    fn price_per_kg_in_cents(&self, _cheese: &str) -> Result<i32, RacletteError> {
        Ok(self.0)
    }
}

/// « Stub » : aucun fromage n'est référencé.
pub struct UnknownCheeseStub;

impl CheesePriceProvider for UnknownCheeseStub {
    fn price_per_kg_in_cents(&self, cheese: &str) -> Result<i32, RacletteError> {
        Err(RacletteError::UnknownCheese(cheese.to_string()))
    }
}

/// « Fake » : une vraie implémentation, simplifiée, qui garde les convives en mémoire.
///
/// `save` ne prend que `&self` : le `RefCell` permet tout de même de modifier la liste.
/// On peut aussi s'en servir comme « spy » et regarder ce qui a été enregistré avec `saved()`.
#[derive(Default)]
pub struct InMemoryGuestRepository {
    guests: RefCell<Vec<Guest>>,
    saved: RefCell<Vec<Guest>>,
}

impl InMemoryGuestRepository {
    pub fn with(guests: Vec<Guest>) -> Self {
        InMemoryGuestRepository {
            guests: RefCell::new(guests),
            saved: RefCell::new(Vec::new()),
        }
    }

    /// Les convives passés à `save`, dans l'ordre des appels.
    pub fn saved(&self) -> Vec<Guest> {
        self.saved.borrow().clone()
    }
}

impl GuestRepository for InMemoryGuestRepository {
    fn find_all(&self) -> Result<Vec<Guest>, RacletteError> {
        Ok(self.guests.borrow().clone())
    }

    fn save(&self, guest: &Guest) -> Result<(), RacletteError> {
        self.guests.borrow_mut().push(guest.clone());
        self.saved.borrow_mut().push(guest.clone());
        Ok(())
    }
}
