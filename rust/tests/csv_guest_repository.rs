//! Tests d'intégration : on utilise un vrai fichier, dans un dossier temporaire
//! supprimé automatiquement à la fin de chaque test.

mod common;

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
#[ignore = "à écrire"]
fn retrouve_un_convive_apres_l_avoir_enregistre() {
    // À vous de jouer !
    todo!("test à écrire");
}

#[test]
#[ignore = "à écrire"]
fn conserve_l_ordre_d_inscription_de_plusieurs_convives() {
    // À vous de jouer !
    todo!("test à écrire");
}

#[test]
#[ignore = "à écrire"]
fn ecrit_l_en_tete_csv_en_premiere_ligne_d_un_nouveau_fichier() {
    // À vous de jouer !
    todo!("test à écrire");
}
