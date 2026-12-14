# 🧀 Raclette Testing Kata (Java · TypeScript · PHP · Rust)

Un kata d'**initiation aux tests unitaires et aux tests d'intégration**, autour d'une application qui organise une soirée raclette : inscription des convives, liste de courses et prix du fromage.

Le même exercice existe en **quatre langages** : choisissez celui avec lequel vous êtes le plus à l'aise. Le code de production est fourni. Une partie des tests est déjà écrite, à titre d'exemple. **C'est à vous d'écrire les autres.**

> ⚠️ **Trois bugs se cachent dans le code de production.** Si vous écrivez vos tests d'après les règles métier ci-dessous, certains vont échouer. Votre mission : écrire les tests, trouver les bugs, puis les corriger.

## Ce que vous allez pratiquer

- La structure d'un test : **Arrange / Act / Assert**.
- Nommer un test pour qu'il décrive un comportement.
- Les assertions : égalité, booléens, exceptions/erreurs.
- Les **cas limites** (0, 1, valeurs pile sur un seuil…).
- Les **doublures de test** : *stub*, *fake*, *mock* / *spy*.
- Les **tests d'intégration** avec de vrais fichiers, dans un dossier temporaire.
- La séparation entre tests unitaires et tests d'intégration, au quotidien et dans la CI.

## Choisissez votre langage

| Langage | Dossier | Prérequis | Tests unitaires | Tests d'intégration | Tout |
|---|---|---|---|---|---|
| Java | [`java/`](java) | JDK 21+, Maven | `mvn test` | `mvn verify` ¹ | `mvn verify` |
| TypeScript | [`typescript/`](typescript) | Node.js 22+ | `npm run test:unit` | `npm run test:integration` | `npm test` |
| PHP | [`php/`](php) | PHP 8.2+, Composer | `composer test:unit` | `composer test:integration` | `composer test` |
| Rust | [`rust/`](rust) | Rust stable (cargo) | `cargo test --lib` | `cargo test --test '*'` | `cargo test` |

Toutes les commandes se lancent depuis le dossier du langage. En TypeScript, lancez d'abord `npm install`, et en PHP `composer install`.

¹ Avec Maven, les tests unitaires (`*Test`) sont lancés par *Surefire* pendant la phase `test`. Les tests d'intégration (`*IT`) sont lancés par *Failsafe* pendant la phase `verify`, donc **après** les tests unitaires.

### Où sont les tests ?

```
java/        src/main/java/raclette/          tests : src/test/java/raclette/*Test.java (unitaires)
                                                      src/test/java/raclette/*IT.java   (intégration)
typescript/  src/                             tests : tests/unit/ et tests/integration/
php/         src/                             tests : tests/Unit/ et tests/Integration/
rust/        src/                             tests unitaires : dans chaque fichier (#[cfg(test)] mod tests)
                                              tests d'intégration : tests/
```

> En Rust, c'est la convention du langage : les tests unitaires vivent à côté du code (ils peuvent voir les éléments privés). Les tests du dossier `tests/` n'utilisent que l'API publique de la bibliothèque.

## Les règles métier

C'est **la spécification** : vos tests doivent la vérifier.

### Convive (`Guest`)
- Un convive a un nom, un appétit et un régime (végétarien ou non).
- Un nom vide ou composé uniquement d'espaces est refusé.

### Fromage (`CheeseCalculator`)
| Appétit | Code | Portion |
|---|---|---|
| Petit appétit | `LIGHT` | 150 g |
| Normal | `NORMAL` | 200 g |
| Gros mangeur | `HEARTY` | 300 g |

- On additionne les portions de tous les convives.
- Le fromager coupe par tranches de 100 g : le total est **arrondi à la centaine de grammes supérieure** (650 g → 700 g ; 500 g → 500 g).
- Aucun convive → 0 g.

### Liste de courses (`ShoppingListBuilder`)
- Fromage : voir ci-dessus.
- Pommes de terre : **250 g par convive**.
- Charcuterie : **150 g par convive non végétarien**.
- Cornichons : **1 bocal pour 4 convives, arrondi au bocal supérieur** (1 convive → 1 bocal, 4 → 1, 5 → 2).
- Aucun convive → liste vide (tout à 0).

### Prix du fromage (`PriceCalculator`)
Tous les prix sont des **centimes entiers**, pour éviter les erreurs d'arrondi des nombres à virgule.
- Prix = grammes × prix au kilo ÷ 1000, **arrondi au centime le plus proche** (150 g à 24,90 €/kg = 3,735 € → 374 centimes).
- **À partir de 2 kg** (2000 g inclus) : **10 % de remise**. La remise est arrondie au centime inférieur (5229 → 5229 − 522 = 4707).
- Une quantité négative est refusée.
- Le prix au kilo vient d'un `CheesePriceProvider`. Un fromage inconnu provoque une erreur `UnknownCheese`.

### Organisation de la soirée (`RaclettePartyPlanner`)
- `registerGuest` inscrit un convive dans le `GuestRepository`. Si un convive du même nom existe déjà (**sans tenir compte de la casse** : `Alice` = `alice`), c'est une erreur `DuplicateGuest` et rien n'est enregistré.
- `plan(fromage)` renvoie le nombre de convives, la liste de courses et le prix du fromage. Sans convive, c'est une erreur `NoGuests`.

### Fichiers CSV (`CsvGuestRepository`, `CsvCheeseCatalog`)
Les deux fichiers sont séparés par des `;` et commencent par une ligne d'en-tête :

```
name;appetite;vegetarian          cheese;price_per_kg_cents
Alice;HEARTY;false                raclette-savoie;2490
Bob;LIGHT;true                    raclette-valais;3290
```

- `CsvGuestRepository.findAll` renvoie une liste vide si le fichier n'existe pas. Sinon, il renvoie les convives dans l'ordre d'inscription.
- `CsvGuestRepository.save` ajoute le convive à la fin du fichier. Si le fichier n'existe pas, il le **crée avec sa ligne d'en-tête**.
- `CsvCheeseCatalog` renvoie le prix d'un fromage du fichier. Il lève `UnknownCheese` si le fromage est absent, et une erreur de fichier si le catalogue n'existe pas.

## Le déroulé

### 0. Lancez les tests
Sur un clone tout neuf, **tout est vert**. Seuls les tests d'exemple s'exécutent : les tests à écrire sont marqués *skipped*, *todo*, *incomplete* ou *ignored* selon le langage. Prenez le temps de lire les tests d'exemple : ils montrent la structure Arrange / Act / Assert et les outils de chaque langage.

### 1. Activez un test, écrivez-le, lancez-le
Chaque test à écrire porte déjà son nom, qui décrit le comportement attendu. Pour l'activer :

| Langage | Test à écrire | Pour l'activer |
|---|---|---|
| Java | `@Disabled("À écrire")` + `fail("Test à écrire")` | supprimez `@Disabled` et `fail(...)`, écrivez le test |
| TypeScript | `it.todo('…')` | remplacez par `it('…', () => { … })` |
| PHP | `$this->markTestIncomplete('Test à écrire')` | supprimez cette ligne, écrivez le test |
| Rust | `#[ignore = "à écrire"]` + `todo!()` | supprimez `#[ignore]` et `todo!()`, écrivez le test |

Avancez **un test à la fois** et relancez les tests à chaque fois.

### 2. Partie 1 : tests unitaires d'une classe isolée
Dans l'ordre : `Guest` → `CheeseCalculator` → `ShoppingListBuilder` → `PriceCalculator`.

- Pensez aux **cas limites** : aucun convive, un seul convive, une valeur juste au-dessous du seuil, puis pile sur le seuil…
- Pour `PriceCalculator`, le prix ne vient pas d'un fichier mais d'un **stub** : une doublure qui renvoie toujours le même prix. Le test ne dépend ainsi que du calcul.

### 3. Partie 2 : tests unitaires avec doublures
`RaclettePartyPlanner` dépend d'un `GuestRepository` et d'un `CheesePriceProvider`. Dans les tests unitaires, on les remplace par des doublures pour tester le planificateur **seul**, vite et sans fichier.

| Doublure | Rôle | Dans ce kata |
|---|---|---|
| **Stub** | renvoie une réponse préparée à l'avance | le prix fixe de 24,90 €/kg |
| **Fake** | une vraie implémentation, simplifiée | `InMemoryGuestRepository` (une liste en mémoire) |
| **Mock / Spy** | enregistre les appels reçus, pour vérifier *comment* il a été utilisé | « `save` a été appelé avec Alice » / « `save` n'a jamais été appelé » |

Outils : **Mockito** (Java), **`vi.fn()`** de Vitest (TypeScript), **`createStub` / `createMock`** de PHPUnit (PHP), doublures écrites à la main dans `src/test_doubles.rs` (Rust).

### 4. Partie 3 : tests d'intégration
On branche cette fois les **vraies** implémentations (`CsvGuestRepository`, `CsvCheeseCatalog`) sur de **vrais fichiers**. Chaque test crée ses fichiers dans un **dossier temporaire**, supprimé après le test : les tests ne dépendent pas les uns des autres ni de la machine.

Dans l'ordre : `CsvCheeseCatalog` → `CsvGuestRepository` → `RaclettePartyPlanner` (intégration).

### 5. Chassez les bugs 🐛
Quand un test écrit d'après la spécification échoue, **corrigez le code de production, pas le test**. Indice :
- deux bugs peuvent être trouvés par des tests unitaires ;
- le troisième **ne peut être trouvé que par un test d'intégration** : les doublures ne l'auraient jamais révélé. Réfléchissez à pourquoi.

À la fin, tous les tests doivent être verts, sans aucun test désactivé.

## Unitaire ou intégration ?

| | Test unitaire | Test d'intégration |
|---|---|---|
| Ce qu'il vérifie | une unité de code (une classe, une fonction) isolée | plusieurs composants branchés ensemble, avec leurs vraies dépendances |
| Dépendances externes | remplacées par des doublures | réelles (ici : le système de fichiers) |
| Vitesse | quelques millisecondes | plus lent |
| Quand il échoue | il désigne précisément le coupable | il dit que *quelque chose* ne va pas dans l'assemblage |
| Combien | beaucoup | moins, sur les chemins importants |

C'est la **pyramide des tests** : une large base de tests unitaires et moins de tests d'intégration, sans doublures.

## Pour aller plus loin
- **Tests paramétrés** : regroupez les cas de `CheeseCalculator` ou des cornichons en un seul test paramétré (`@ParameterizedTest`, `it.each`, `#[DataProvider]`, ou une boucle sur des cas en Rust).
- **Couverture de code** : mesurez-la (JaCoCo, `vitest --coverage`, `phpunit --coverage-text` avec Xdebug/PCOV, `cargo llvm-cov`). Une ligne couverte est-elle forcément bien testée ?
- **TDD** : ajoutez une nouvelle règle en écrivant le test **avant** le code. Par exemple : « 1 bouteille de vin blanc pour 3 convives non végétariens, arrondi à la bouteille supérieure », ou « les convives `HEARTY` mangent 350 g de pommes de terre ».

## Branche `solution`
La branche [`solution`](../../tree/solution) contient tous les tests écrits et les trois bugs corrigés. Ne la regardez qu'à la fin !

## Outillage du dépôt

Ce fork ne travaille que la version **Java** du kata : les quatre workflows d'origine (un par langage) sont remplacés par une CI unique. Il reprend les règles de mon socle ([Jeeiib/socle-web](https://github.com/Jeeiib/socle-web)), adaptées à Java :

- **CI** (`.github/workflows/ci.yml`) : actionlint, puis `mvn verify` dans `java/` (tests unitaires, tests d'intégration, seuil de couverture JaCoCo bloquant, réglé par `couverture.minimum` dans `java/pom.xml`).
- **Sécurité** (`.github/workflows/security.yml`) : gitleaks sur tout l'historique, Semgrep (`p/java`), CodeQL. Relancé chaque lundi.
- **Dépendances** : Dependabot (Maven et GitHub Actions), fusion automatique des mineures et correctifs une fois la CI verte.
- **Branche `main` protégée** (`.github/rulesets/main.json`, appliqué par `scripts/appliquer-ruleset.sh`) : PR obligatoire, squash seul, checks `actionlint` et `tests` requis.
- **Commits** : Conventional Commits, vérifiés par le hook `commit-msg`. Après un clone, activer les hooks une fois :

```bash
git config core.hooksPath .githooks
```

## Licence
Ce projet est distribué sous licence MIT. Voir le fichier [LICENSE](LICENSE).

---
Bonne raclette, et bons tests ! 🥔🧀
