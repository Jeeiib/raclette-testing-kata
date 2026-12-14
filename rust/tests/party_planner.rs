//! Tests d'intégration : le planificateur est branché sur les vraies implémentations
//! (fichiers CSV), sans aucune doublure de test.

mod common;

use raclette::{
    Appetite, CsvCheeseCatalog, CsvGuestRepository, Guest, PartyPlan, RaclettePartyPlanner,
    RacletteError, ShoppingList,
};
use tempfile::tempdir;

#[test]
fn prepare_le_plan_de_la_soiree_a_partir_des_fichiers_csv() {
    // Arrange
    let dir = tempdir().unwrap();
    let guests_file = common::write_file(
        &dir,
        "guests.csv",
        "name;appetite;vegetarian\nAlice;HEARTY;false\nBob;LIGHT;true\nChloé;NORMAL;false\nDavid;NORMAL;true\n",
    );
    let guests = CsvGuestRepository::new(guests_file);
    let catalog = CsvCheeseCatalog::new(common::write_file(&dir, "cheeses.csv", common::CHEESES_CSV));
    let planner = RaclettePartyPlanner::new(&guests, &catalog);

    // Act
    let plan = planner.plan("raclette-valais").unwrap();

    // Assert
    let expected = PartyPlan {
        guest_count: 4,
        shopping_list: ShoppingList {
            cheese_grams: 900,
            potato_grams: 1000,
            charcuterie_grams: 300,
            pickle_jars: 1,
        },
        cheese_cost_in_cents: 2961,
    };
    assert_eq!(plan, expected);
}

#[test]
fn inscrit_des_convives_puis_prepare_le_plan_de_la_soiree() {
    let dir = tempdir().unwrap();
    let guests = CsvGuestRepository::new(dir.path().join("guests.csv"));
    let catalog = CsvCheeseCatalog::new(common::write_file(&dir, "cheeses.csv", common::CHEESES_CSV));
    let planner = RaclettePartyPlanner::new(&guests, &catalog);

    planner.register_guest(&Guest::new("Alice", Appetite::Hearty, false).unwrap()).unwrap();
    planner.register_guest(&Guest::new("Bob", Appetite::Light, true).unwrap()).unwrap();
    planner.register_guest(&Guest::new("Chloé", Appetite::Normal, false).unwrap()).unwrap();
    let plan = planner.plan("raclette-savoie").unwrap();

    let expected = PartyPlan {
        guest_count: 3,
        shopping_list: ShoppingList {
            cheese_grams: 700,
            potato_grams: 750,
            charcuterie_grams: 300,
            pickle_jars: 1,
        },
        cheese_cost_in_cents: 1743,
    };
    assert_eq!(plan, expected);
}

#[test]
fn refuse_un_convive_deja_inscrit_dans_le_fichier() {
    let dir = tempdir().unwrap();
    let guests = CsvGuestRepository::new(dir.path().join("guests.csv"));
    let catalog = CsvCheeseCatalog::new(common::write_file(&dir, "cheeses.csv", common::CHEESES_CSV));
    let planner = RaclettePartyPlanner::new(&guests, &catalog);
    planner.register_guest(&Guest::new("Alice", Appetite::Hearty, false).unwrap()).unwrap();

    let result = planner.register_guest(&Guest::new("alice", Appetite::Light, true).unwrap());

    assert!(matches!(result, Err(RacletteError::DuplicateGuest(_))));
}
