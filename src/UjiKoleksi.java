import eksepsi.MusikException;
import java.util.Comparator;
import java.util.List;
import layanan.InventarisStudio;
import model.AlatMusik;
import model.DrumSet;
import model.Gitar;
import model.Keyboard;

public class UjiKoleksi {

    public static void main(String[] args) {
        InventarisStudio inventaris = new InventarisStudio();

        try {
            inventaris.tambah(new Keyboard("KB-02", "Roland Juno-DS", 2023, 61, 10));
            inventaris.tambah(new Gitar("GT-02", "Gibson Les Paul", 2021, "Elektrik", true));
            inventaris.tambah(new DrumSet("DR-02", "Tama Imperialstar", 2022, 5, 1, 2)); // Stick kurang -> tidak siap

            System.out.println("=== UJI PENCARIAN KODE (HashMap) ===");
            AlatMusik dicari = inventaris.cariKode("GT-02");
            System.out.println("Hasil cari GT-02: " + (dicari != null ? dicari.deskripsi() : "Tidak ditemukan"));

            System.out.println("\n=== UJI PENGURUTAN TAHUN PEROLEHAN ===");
            List<AlatMusik> urutTahun = inventaris.urut(Comparator.comparingInt(AlatMusik::getTahunPerolehan));
            for (AlatMusik a : urutTahun) {
                System.out.println(a.deskripsi() + " | Siap: " + a.siapDipinjam());
            }

            System.out.println("\nTotal alat siap dipinjam: " + inventaris.hitungSiapDipinjam());

        } catch (MusikException e) {
            System.out.println("Error uji koleksi: " + e.getMessage());
        }
    }
}