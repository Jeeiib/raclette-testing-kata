<?php

declare(strict_types=1);

namespace Raclette\Tests\Integration;

use PHPUnit\Framework\Attributes\Test;
use PHPUnit\Framework\Attributes\TestDox;
use PHPUnit\Framework\TestCase;
use Raclette\Appetite;
use Raclette\CsvGuestRepository;
use Raclette\Guest;

/**
 * Tests d'intégration : on utilise un vrai fichier, dans un dossier temporaire.
 */
final class CsvGuestRepositoryTest extends TestCase
{
    use TemporaryDirectory;

    #[Test]
    #[TestDox("renvoie une liste vide quand le fichier n'existe pas encore")]
    public function emptyWhenTheFileDoesNotExist(): void
    {
        $repository = new CsvGuestRepository($this->tempDir . '/guests.csv');

        self::assertSame([], $repository->findAll());
    }

    #[Test]
    #[TestDox("lit les convives d'un fichier existant")]
    public function readsAnExistingFile(): void
    {
        // Arrange
        $file = $this->tempDir . '/guests.csv';
        file_put_contents($file, "name;appetite;vegetarian\nAlice;HEARTY;false\nBob;LIGHT;true\n");
        $repository = new CsvGuestRepository($file);

        // Act
        $guests = $repository->findAll();

        // Assert
        self::assertEquals([
            new Guest('Alice', Appetite::HEARTY, false),
            new Guest('Bob', Appetite::LIGHT, true),
        ], $guests);
    }

    #[Test]
    #[TestDox("retrouve un convive après l'avoir enregistré")]
    public function findsASavedGuest(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    #[Test]
    #[TestDox("conserve l'ordre d'inscription de plusieurs convives")]
    public function keepsTheRegistrationOrder(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }

    #[Test]
    #[TestDox("écrit l'en-tête CSV en première ligne d'un nouveau fichier")]
    public function writesTheHeaderInANewFile(): void
    {
        // À vous de jouer !
        $this->markTestIncomplete('Test à écrire');
    }
}
