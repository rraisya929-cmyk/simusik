package basisdata;

import java.sql.SQLException;
import model.AlatMusik;
import model.Gitar;
import model.Keyboard;

public class UjiBasisData {

    public static void main(String[] args) {
        AlatMusikDAO dao = new AlatMusikDAOMySQL();

        try {
            System.out.println("=== UJI KONEKSI & SIMPAN DATA KE MYSQL ===");
            dao.simpan(new Gitar("GT-01", "Fender Stratocaster", 2023, "Elektrik", true, "SN-GT01", "Studio A"));
            dao.simpan(new Keyboard("KB-01", "Yamaha P-125", 2022, 88, 20, "SN-KB01", "Studio B"));

            System.out.println("=== DATA DI TABEL alat_musik ===");
            for (AlatMusik a : dao.ambilSemua()) {
                System.out.println(a.laporanRingkas());
            }

            dao.perbaruiStatus("GT-01", "DIPINJAM");
            AlatMusik cek = dao.cariKode("GT-01");
            System.out.println("\nStatus GT-01 setelah diubah: " + (cek != null ? cek.getStatus() : "-"));

        } catch (SQLException e) {
            System.out.println("Gagal terhubung ke MySQL: " + e.getMessage());
        }
    }
}