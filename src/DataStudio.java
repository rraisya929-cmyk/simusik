import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DataStudio {

    public static class Alat {
        public String kode, nama, jenis, status;
        public int tarif;

        public Alat(String kode, String nama, String jenis, String status, int tarif) {
            this.kode = kode;
            this.nama = nama;
            this.jenis = jenis;
            this.status = status;
            this.tarif = tarif;
        }
    }

    public static class Pinjaman {
        public int id;
        public String peminjam, nim, kodeAlat, namaAlat, tglPinjam, tglKembali, status;

        public Pinjaman(int id, String peminjam, String nim, String kodeAlat,
                        String namaAlat, String tglPinjam, String tglKembali, String status) {
            this.id = id;
            this.peminjam = peminjam;
            this.nim = nim;
            this.kodeAlat = kodeAlat;
            this.namaAlat = namaAlat;
            this.tglPinjam = tglPinjam;
            this.tglKembali = tglKembali;
            this.status = status;
        }
    }

    private static final String DB_URL  = "jdbc:mysql://localhost:3306/db_studio_musik";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "";

    public static List<Alat> daftarAlat = new ArrayList<>();
    public static List<Pinjaman> daftarPinjam = new ArrayList<>();
    private static int urutanId = 1;
    private static boolean sudahDiisi = false;

    public static void muatAwal() {
        if (sudahDiisi) return;
        sudahDiisi = true;

        daftarAlat.add(new Alat("GTR-01", "Fender Stratocaster", "Gitar", "Tersedia", 50000));
        daftarAlat.add(new Alat("KBD-01", "Yamaha PSR-SX700", "Keyboard", "Tersedia", 75000));
        daftarAlat.add(new Alat("DRM-01", "Pearl Export Drum Set", "DrumSet", "Dipinjam", 120000));
        daftarAlat.add(new Alat("BAS-01", "Ibanez SR300E", "Bass", "Tersedia", 45000));

        daftarPinjam.add(new Pinjaman(
                urutanId++, "peminjam", "2505181092", "DRM-01",
                "Pearl Export Drum Set", LocalDate.now().toString(),
                LocalDate.now().plusDays(1).toString(), "Dipinjam"
        ));

        tarikDariMySQLJikaAda();
    }

    private static Connection koneksiMySQL() {
        try {
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        } catch (SQLException e) {
            return null;
        }
    }

    public static void tarikDariMySQLJikaAda() {
        try (Connection c = koneksiMySQL()) {
            if (c == null) return;
            ResultSet rs = c.createStatement().executeQuery("SELECT * FROM alat_musik ORDER BY kode_alat");
            List<Alat> tempA = new ArrayList<>();
            while (rs.next()) {
                tempA.add(new Alat(
                        rs.getString("kode_alat"),
                        rs.getString("nama_alat"),
                        rs.getString("jenis_alat"),
                        rs.getString("status_alat"),
                        rs.getInt("tarif_sewa")
                ));
            }
            if (!tempA.isEmpty()) daftarAlat = tempA;

            ResultSet rs2 = c.createStatement().executeQuery(
                    "SELECT p.*, a.nama_alat FROM peminjaman_musik p " +
                    "LEFT JOIN alat_musik a ON p.kode_alat = a.kode_alat ORDER BY p.id_pinjam DESC");
            List<Pinjaman> tempP = new ArrayList<>();
            while (rs2.next()) {
                tempP.add(new Pinjaman(
                        rs2.getInt("id_pinjam"),
                        rs2.getString("nama_peminjam"),
                        rs2.getString("nim_kontak"),
                        rs2.getString("kode_alat"),
                        rs2.getString("nama_alat") != null ? rs2.getString("nama_alat") : rs2.getString("kode_alat"),
                        rs2.getString("tgl_pinjam"),
                        rs2.getString("tgl_kembali"),
                        rs2.getString("status_pinjam")
                ));
            }
            if (!tempP.isEmpty()) daftarPinjam = tempP;
        } catch (Exception ignored) {
        }
    }

    public static void tambahAlat(String kode, String nama, String jenis, int tarif) {
        daftarAlat.add(new Alat(kode, nama, jenis, "Tersedia", tarif));
        try (Connection c = koneksiMySQL()) {
            if (c != null) {
                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO alat_musik (kode_alat, nama_alat, jenis_alat, status_alat, tarif_sewa) VALUES (?,?,?,'Tersedia',?)");
                ps.setString(1, kode);
                ps.setString(2, nama);
                ps.setString(3, jenis);
                ps.setInt(4, tarif);
                ps.executeUpdate();
            }
        } catch (Exception ignored) {
        }
    }

    public static void hapusAlat(String kode) {
        daftarAlat.removeIf(a -> a.kode.equals(kode));
        try (Connection c = koneksiMySQL()) {
            if (c != null) {
                PreparedStatement ps = c.prepareStatement("DELETE FROM alat_musik WHERE kode_alat=?");
                ps.setString(1, kode);
                ps.executeUpdate();
            }
        } catch (Exception ignored) {
        }
    }

    public static void pinjamAlat(String peminjam, String nim, String kodeAlat, String namaAlat, String tglP, String tglK) {
        for (Alat a : daftarAlat) {
            if (a.kode.equals(kodeAlat)) a.status = "Dipinjam";
        }
        daftarPinjam.add(0, new Pinjaman(urutanId++, peminjam, nim, kodeAlat, namaAlat, tglP, tglK, "Dipinjam"));
        try (Connection c = koneksiMySQL()) {
            if (c != null) {
                PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO peminjaman_musik (nama_peminjam, nim_kontak, kode_alat, tgl_pinjam, tgl_kembali, status_pinjam) VALUES (?,?,?,?,?,'Dipinjam')");
                ps.setString(1, peminjam);
                ps.setString(2, nim);
                ps.setString(3, kodeAlat);
                ps.setString(4, tglP);
                ps.setString(5, tglK);
                ps.executeUpdate();

                PreparedStatement ps2 = c.prepareStatement("UPDATE alat_musik SET status_alat='Dipinjam' WHERE kode_alat=?");
                ps2.setString(1, kodeAlat);
                ps2.executeUpdate();
            }
        } catch (Exception ignored) {
        }
    }

    public static void kembalikanAlat(int idPinjam, String kodeAlat) {
        for (Pinjaman p : daftarPinjam) {
            if (p.id == idPinjam) p.status = "Dikembalikan";
        }
        for (Alat a : daftarAlat) {
            if (a.kode.equals(kodeAlat)) a.status = "Tersedia";
        }
        try (Connection c = koneksiMySQL()) {
            if (c != null) {
                PreparedStatement ps = c.prepareStatement("UPDATE peminjaman_musik SET status_pinjam='Dikembalikan' WHERE id_pinjam=?");
                ps.setInt(1, idPinjam);
                ps.executeUpdate();

                PreparedStatement ps2 = c.prepareStatement("UPDATE alat_musik SET status_alat='Tersedia' WHERE kode_alat=?");
                ps2.setString(1, kodeAlat);
                ps2.executeUpdate();
            }
        } catch (Exception ignored) {
        }
    }
}