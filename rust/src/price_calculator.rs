use crate::RacletteError;

const VOLUME_DISCOUNT_THRESHOLD_GRAMS: i32 = 2000;

/// Fournit le prix d'un fromage.
pub trait CheesePriceProvider {
    /// Le prix au kilo, en centimes, ou `RacletteError::UnknownCheese`.
    fn price_per_kg_in_cents(&self, cheese: &str) -> Result<i32, RacletteError>;
}

/// Calcule le prix du fromage, remise volume comprise.
pub struct PriceCalculator<'a> {
    price_provider: &'a dyn CheesePriceProvider,
}

impl<'a> PriceCalculator<'a> {
    pub fn new(price_provider: &'a dyn CheesePriceProvider) -> Self {
        PriceCalculator { price_provider }
    }

    /// Le prix en centimes de `grams` grammes de `cheese`.
    pub fn cheese_cost(&self, cheese: &str, grams: i32) -> Result<i32, RacletteError> {
        if grams < 0 {
            return Err(RacletteError::NegativeQuantity(grams));
        }
        let price_per_kg = self.price_provider.price_per_kg_in_cents(cheese)?;
        let mut cost = (grams * price_per_kg + 500) / 1000;

        if grams > VOLUME_DISCOUNT_THRESHOLD_GRAMS {
            cost -= cost / 10;
        }
        Ok(cost)
    }
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::test_doubles::StubPrice;

    /// Doublure de test de type « stub » : elle renvoie toujours le même prix, sans lire de fichier.
    const STUB_PRICE_2490: StubPrice = StubPrice(2490);

    #[test]
    fn calcule_le_prix_d_un_kilo_de_fromage() {
        // Arrange
        let calculator = PriceCalculator::new(&STUB_PRICE_2490);

        // Act
        let cost = calculator.cheese_cost("raclette-savoie", 1000).unwrap();

        // Assert
        assert_eq!(cost, 2490);
    }

    #[test]
    #[ignore = "à écrire"]
    fn arrondit_le_prix_au_centime_le_plus_proche() {
        // À vous de jouer !
        todo!("test à écrire");
    }

    #[test]
    #[ignore = "à écrire"]
    fn n_applique_pas_de_remise_en_dessous_de_2_kg() {
        // À vous de jouer !
        todo!("test à écrire");
    }

    #[test]
    #[ignore = "à écrire"]
    fn applique_10_pourcent_de_remise_a_partir_de_2_kg() {
        // À vous de jouer !
        todo!("test à écrire");
    }

    #[test]
    #[ignore = "à écrire"]
    fn arrondit_la_remise_au_centime_inferieur() {
        // À vous de jouer !
        todo!("test à écrire");
    }

    #[test]
    #[ignore = "à écrire"]
    fn refuse_une_quantite_negative() {
        // À vous de jouer !
        todo!("test à écrire");
    }

    #[test]
    #[ignore = "à écrire"]
    fn laisse_remonter_l_erreur_quand_le_fromage_est_inconnu() {
        // À vous de jouer ! (indice : regardez crate::test_doubles::UnknownCheeseStub)
        todo!("test à écrire");
    }
}
