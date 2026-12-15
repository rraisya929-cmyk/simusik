package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class GitarTest {

    @Test
    @DisplayName("Gitar dengan senar lengkap siap dipinjam")
    void gitarSenarLengkap() {
        Gitar g = new Gitar("GT-10", "Ibanez RG", 2023, "Elektrik", true);
        assertTrue(g.siapDipinjam());
    }

    @Test
    @DisplayName("Gitar tanpa senar lengkap tidak siap dipinjam")
    void gitarSenarTidakLengkap() {
        Gitar g = new Gitar("GT-11", "Cort Akustik", 2022, "Akustik", false);
        assertEquals(false, g.siapDipinjam());
    }
}