<?php

declare(strict_types=1);

namespace Raclette\Tests\Integration;

/** Un vrai dossier temporaire, créé avant chaque test et supprimé après. */
trait TemporaryDirectory
{
    private string $tempDir;

    protected function setUp(): void
    {
        $this->tempDir = sys_get_temp_dir() . '/raclette-' . bin2hex(random_bytes(6));
        mkdir($this->tempDir);
    }

    protected function tearDown(): void
    {
        foreach (glob($this->tempDir . '/*') ?: [] as $file) {
            unlink($file);
        }
        rmdir($this->tempDir);
    }
}
