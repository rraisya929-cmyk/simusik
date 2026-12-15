import aturan.DendaHarianStudio;
import eksepsi.MusikException;
import java.time.LocalDate;
import layanan.InventarisStudio;
import layanan.LayananPinjamStudio;
import model.AlatMusik;
import model.DrumSet;
import model.Gitar;
import model.Keyboard;
import transaksi.PeminjamanMusik;

public class Main {

    public static void main(String[] args) {
        InventarisStudio inventaris = new InventarisStudio();
        LayananPinjamStudio layanan = new LayananPinjamStudio();
        DendaHarianStudio aturanDenda = new DendaHarianStudio(25000L);

        try {
            Gitar gitar = new Gitar("GT-01", "Fender Stratocaster", 2023, "Elektrik", true, "SN-GT01", "Studio A");
            Keyboard keyboard = new Keyboard("KB-01", "Yamaha P-125", 2022, 88, 20, "SN-KB01", "Studio B");
            DrumSet drum = new DrumSet("DR-01", "Pearl Export 5-Piece", 2024, 5, 4, 2, "SN-DR01", "Studio Utama");

            inventaris.tambah(gitar);
            inventaris.tambah(keyboard);
            inventaris.tambah(drum);

            System.out.println("=== DAFTAR ALAT MUSIK STUDIO ===");
            for (AlatMusik a : inventaris.urutBawaan()) {
                System.out.println(a.laporanRingkas());
            }

            LocalDate tglPinjam = LocalDate.of(2026, 12, 1);
            PeminjamanMusik trx = layanan.pinjam("TRX-01", "Band Senja", gitar, 1, 3, tglPinjam);
            System.out.println("\nBerhasil meminjam: " + gitar.getNama() + " | Status: " + gitar.getStatus());

            LocalDate tglKembali = LocalDate.of(2026, 12, 6); // Terlambat 2 hari
            layanan.kembalikan(trx, tglKembali);
            long denda = layanan.hitungDenda(trx, aturanDenda, tglKembali);
            System.out.println("Dikembalikan pada " + tglKembali + " | Denda: Rp " + denda);

        } catch (MusikException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}