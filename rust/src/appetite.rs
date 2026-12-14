/// Appétit d'un convive : détermine sa portion de fromage.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum Appetite {
    Light,
    Normal,
    Hearty,
}

impl Appetite {
    /// Portion de fromage, en grammes.
    pub fn cheese_grams(self) -> i32 {
        match self {
            Appetite::Light => 150,
            Appetite::Normal => 200,
            Appetite::Hearty => 300,
        }
    }

    /// Nom utilisé dans les fichiers CSV.
    pub fn as_str(self) -> &'static str {
        match self {
            Appetite::Light => "LIGHT",
            Appetite::Normal => "NORMAL",
            Appetite::Hearty => "HEARTY",
        }
    }

    pub fn parse(value: &str) -> Option<Appetite> {
        match value {
            "LIGHT" => Some(Appetite::Light),
            "NORMAL" => Some(Appetite::Normal),
            "HEARTY" => Some(Appetite::Hearty),
            _ => None,
        }
    }
}
