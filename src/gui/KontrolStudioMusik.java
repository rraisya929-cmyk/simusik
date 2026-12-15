package gui;

import aturan.DendaHarianStudio;
import eksepsi.MusikException;
import java.io.IOException;
import java.time.LocalDate;
import model.AlatMusik;
import model.DrumSet;
import model.Gitar;
import model.Keyboard;
import layanan.InventarisStudio;
import layanan.LayananPinjamStudio;
import transaksi.PeminjamanMusik;

public class KontrolStudioMusik {

    private final InventarisStudio inventaris = new InventarisStudio();
    private final LayananPinjamStudio layananPinjam = new LayananPinjamStudio();
    private final DendaHarianStudio aturanDenda = new DendaHarianStudio(25000L);

    public KontrolStudioMusik() {
        isiDataAwal();
    }

    private void isiDataAwal() {
        try {
            inventaris.tambah(new Gitar("GT-01", "Fender Stratocaster", 2023, "Elektrik", true, "SN-GT01", "Studio A"));
            inventaris.tambah(new Keyboard("KB-01", "Yamaha P-125", 2022, 88, 20, "SN-KB01", "Studio B"));
            inventaris.tambah(new DrumSet("DR-01", "Pearl Export 5-Piece", 2024, 5, 4, 2, "SN-DR01", "Studio Utama"));
        } catch (MusikException ignored) {
        }
    }

    public InventarisStudio getInventaris() {
        return inventaris;
    }

    public LayananPinjamStudio getLayananPinjam() {
        return layananPinjam;
    }

    public void tambahAlat(AlatMusik alat) throws MusikException {
        inventaris.tambah(alat);
    }

    public PeminjamanMusik pinjamAlat(String namaPeminjam, AlatMusik alat, int hariPinjam) throws MusikException {
        String id = "TRX-" + (layananPinjam.semuaRiwayat().size() + 1);
        return layananPinjam.pinjam(id, namaPeminjam, alat, 1, hariPinjam, LocalDate.now());
    }

    public long kembalikanAlat(PeminjamanMusik transaksi, LocalDate tanggalKembali) {
        layananPinjam.kembalikan(transaksi, tanggalKembali);
        return layananPinjam.hitungDenda(transaksi, aturanDenda, tanggalKembali);
    }

    public void eksporCSV(String berkas) throws IOException {
        inventaris.eksporCSV(berkas);
    }
}