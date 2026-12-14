//! Kata d'initiation aux tests unitaires et d'intégration autour de la raclette.
//!
//! Les tests unitaires sont dans chaque module (`#[cfg(test)] mod tests`),
//! les tests d'intégration dans le dossier `tests/`.

mod appetite;
mod cheese_calculator;
mod csv_cheese_catalog;
mod csv_guest_repository;
mod error;
mod guest;
mod party_planner;
mod price_calculator;
mod shopping_list;

#[cfg(test)]
mod test_doubles;

pub use appetite::Appetite;
pub use cheese_calculator::CheeseCalculator;
pub use csv_cheese_catalog::CsvCheeseCatalog;
pub use csv_guest_repository::{CsvGuestRepository, HEADER};
pub use error::RacletteError;
pub use guest::{Guest, GuestRepository};
pub use party_planner::{PartyPlan, RaclettePartyPlanner};
pub use price_calculator::{CheesePriceProvider, PriceCalculator};
pub use shopping_list::{ShoppingList, ShoppingListBuilder};
