package layanan;

import eksepsi.AlatMusikSedangDipinjamException;
import eksepsi.MusikException;
import java.time.LocalDate;
import model.Gitar;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LayananPinjamStudioTest {

    @Test
    @DisplayName("Alat musik yang sedang dipinjam tidak bisa dipinjam ulang")
    void alatSedangDipinjam() throws MusikException {
        LayananPinjamStudio layanan = new LayananPinjamStudio();
        Gitar gitar = new Gitar("GT-20", "Yamaha Pacifica", 2024, "Elektrik", true);

        layanan.pinjam("TRX-1", "Band Senja", gitar, 1, 3, LocalDate.of(2026, 12, 4));
        assertThrows(AlatMusikSedangDipinjamException.class, () ->
                layanan.pinjam("TRX-2", "Band Pagi", gitar, 1, 3, LocalDate.of(2026, 12, 4)));
    }
}