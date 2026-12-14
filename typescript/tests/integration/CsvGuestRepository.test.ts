import { mkdtempSync, readFileSync, rmSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import { afterEach, beforeEach, describe, expect, it } from 'vitest';
import { CsvGuestRepository } from '../../src/CsvGuestRepository.js';
import { Guest } from '../../src/Guest.js';

/**
 * Tests d'intégration : on utilise un vrai fichier, dans un dossier temporaire
 * créé avant chaque test et supprimé après.
 */
describe('CsvGuestRepository', () => {
  let tempDir: string;
  let file: string;

  beforeEach(() => {
    tempDir = mkdtempSync(join(tmpdir(), 'raclette-'));
    file = join(tempDir, 'guests.csv');
  });

  afterEach(() => {
    rmSync(tempDir, { recursive: true, force: true });
  });

  it("renvoie une liste vide quand le fichier n'existe pas encore", () => {
    const repository = new CsvGuestRepository(file);

    expect(repository.findAll()).toEqual([]);
  });

  it("lit les convives d'un fichier existant", () => {
    // Arrange
    writeFileSync(file, 'name;appetite;vegetarian\nAlice;HEARTY;false\nBob;LIGHT;true\n');
    const repository = new CsvGuestRepository(file);

    // Act
    const guests = repository.findAll();

    // Assert
    expect(guests).toEqual([new Guest('Alice', 'HEARTY', false), new Guest('Bob', 'LIGHT', true)]);
  });

  it.todo("retrouve un convive après l'avoir enregistré");

  it.todo("conserve l'ordre d'inscription de plusieurs convives");

  it.todo("écrit l'en-tête CSV en première ligne d'un nouveau fichier");
});
