use std::fs;
use std::path::{Path, PathBuf};

use crate::{CheesePriceProvider, RacletteError};

/// Catalogue de prix lu depuis un fichier CSV :
///
/// ```text
/// cheese;price_per_kg_cents
/// raclette-savoie;2490
/// ```
pub struct CsvCheeseCatalog {
    path: PathBuf,
}

impl CsvCheeseCatalog {
    pub fn new(path: impl AsRef<Path>) -> Self {
        CsvCheeseCatalog {
            path: path.as_ref().to_path_buf(),
        }
    }
}

impl CheesePriceProvider for CsvCheeseCatalog {
    fn price_per_kg_in_cents(&self, cheese: &str) -> Result<i32, RacletteError> {
        let content = fs::read_to_string(&self.path)?;
        for line in content.lines().skip(1) {
            if let Some((name, price)) = line.split_once(';') {
                if name.trim() == cheese {
                    return price
                        .trim()
                        .parse()
                        .map_err(|_| RacletteError::InvalidCsvLine(line.to_string()));
                }
            }
        }
        Err(RacletteError::UnknownCheese(cheese.to_string()))
    }
}
