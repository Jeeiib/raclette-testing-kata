//! Tests d'intégration : on utilise un vrai fichier, dans un dossier temporaire
//! supprimé automatiquement à la fin de chaque test.

mod common;

use std::fs;

use raclette::{Appetite, CsvGuestRepository, Guest, GuestRepository};
use tempfile::tempdir;

#[test]
fn renvoie_une_liste_vide_quand_le_fichier_n_existe_pas_encore() {
    let dir = tempdir().unwrap();
    let repository = CsvGuestRepository::new(dir.path().join("guests.csv"));

    assert_eq!(repository.find_all().unwrap(), vec![]);
}

#[test]
fn lit_les_convives_d_un_fichier_existant() {
    // Arrange
    let dir = tempdir().unwrap();
    let file = common::write_file(
        &dir,
        "guests.csv",
        "name;appetite;vegetarian\nAlice;HEARTY;false\nBob;LIGHT;true\n",
    );
    let repository = CsvGuestRepository::new(file);

    // Act
    let guests = repository.find_all().unwrap();

    // Assert
    let expected = vec![
        Guest::new("Alice", Appetite::Hearty, false).unwrap(),
        Guest::new("Bob", Appetite::Light, true).unwrap(),
    ];
    assert_eq!(guests, expected);
}

#[test]
fn retrouve_un_convive_apres_l_avoir_enregistre() {
    let dir = tempdir().unwrap();
    let repository = CsvGuestRepository::new(dir.path().join("guests.csv"));
    let alice = Guest::new("Alice", Appetite::Hearty, false).unwrap();

    repository.save(&alice).unwrap();

    assert_eq!(repository.find_all().unwrap(), vec![alice]);
}

#[test]
fn conserve_l_ordre_d_inscription_de_plusieurs_convives() {
    let dir = tempdir().unwrap();
    let repository = CsvGuestRepository::new(dir.path().join("guests.csv"));
    let alice = Guest::new("Alice", Appetite::Hearty, false).unwrap();
    let bob = Guest::new("Bob", Appetite::Light, true).unwrap();
    let chloe = Guest::new("Chloé", Appetite::Normal, false).unwrap();

    repository.save(&alice).unwrap();
    repository.save(&bob).unwrap();
    repository.save(&chloe).unwrap();

    assert_eq!(repository.find_all().unwrap(), vec![alice, bob, chloe]);
}

#[test]
fn ecrit_l_en_tete_csv_en_premiere_ligne_d_un_nouveau_fichier() {
    let dir = tempdir().unwrap();
    let file = dir.path().join("guests.csv");
    let repository = CsvGuestRepository::new(&file);

    repository.save(&Guest::new("Alice", Appetite::Hearty, false).unwrap()).unwrap();

    assert_eq!(
        fs::read_to_string(&file).unwrap(),
        "name;appetite;vegetarian\nAlice;HEARTY;false\n"
    );
}
