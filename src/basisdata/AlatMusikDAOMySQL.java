package basisdata;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.AlatMusik;
import model.DrumSet;
import model.Gitar;
import model.Keyboard;

public class AlatMusikDAOMySQL implements AlatMusikDAO {

    @Override
    public void simpan(AlatMusik alat) throws SQLException {
        String sql = """
                INSERT INTO alat_musik
                (kode_alat, nama, jenis, tahun_perolehan, status, detail_utama, detail_sekunder, nomor_seri, lokasi_studio)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                ON DUPLICATE KEY UPDATE
                    nama = VALUES(nama),
                    jenis = VALUES(jenis),
                    tahun_perolehan = VALUES(tahun_perolehan),
                    status = VALUES(status),
                    detail_utama = VALUES(detail_utama),
                    detail_sekunder = VALUES(detail_sekunder),
                    nomor_seri = VALUES(nomor_seri),
                    lokasi_studio = VALUES(lokasi_studio)
                """;

        String detailUtama = "";
        String detailSekunder = "";
        String nomorSeri = "-";
        String lokasi = "Studio A";

        if (alat instanceof Gitar g) {
            detailUtama = g.getTipeGitar();
            detailSekunder = String.valueOf(g.isSenarLengkap());
            nomorSeri = g.getNomorSeri();
            lokasi = g.getLokasiStudio();
        } else if (alat instanceof Keyboard k) {
            detailUtama = String.valueOf(k.getJumlahTuts());
            detailSekunder = String.valueOf(k.getHariSejakKalibrasi());
            nomorSeri = k.nomorSeri();
            lokasi = k.lokasiStudio();
        } else if (alat instanceof DrumSet d) {
            detailUtama = String.valueOf(d.getJumlahBagian());
            detailSekunder = d.getJumlahStickSiap() + "/" + d.getMinimumStick();
            nomorSeri = d.getNomorSeri();
            lokasi = d.getLokasiStudio();
        }

        try (Connection conn = KoneksiBasisData.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, alat.getKodeAlat());
            ps.setString(2, alat.getNama());
            ps.setString(3, alat.getJenis());
            ps.setInt(4, alat.getTahunPerolehan());
            ps.setString(5, alat.getStatus());
            ps.setString(6, detailUtama);
            ps.setString(7, detailSekunder);
            ps.setString(8, nomorSeri);
            ps.setString(9, lokasi);
            ps.executeUpdate();
        }
    }

    @Override
    public AlatMusik cariKode(String kodeAlat) throws SQLException {
        String sql = "SELECT * FROM alat_musik WHERE kode_alat = ?";
        try (Connection conn = KoneksiBasisData.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kodeAlat);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return bentukAlat(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<AlatMusik> ambilSemua() throws SQLException {
        String sql = "SELECT * FROM alat_musik ORDER BY kode_alat ASC";
        List<AlatMusik> daftar = new ArrayList<>();

        try (Connection conn = KoneksiBasisData.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                AlatMusik alat = bentukAlat(rs);
                if (alat != null) {
                    daftar.add(alat);
                }
            }
        }
        return daftar;
    }

    @Override
    public void perbaruiStatus(String kodeAlat, String statusBaru) throws SQLException {
        String sql = "UPDATE alat_musik SET status = ? WHERE kode_alat = ?";
        try (Connection conn = KoneksiBasisData.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, statusBaru);
            ps.setString(2, kodeAlat);
            ps.executeUpdate();
        }
    }

    @Override
    public void hapus(String kodeAlat) throws SQLException {
        String sql = "DELETE FROM alat_musik WHERE kode_alat = ?";
        try (Connection conn = KoneksiBasisData.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kodeAlat);
            ps.executeUpdate();
        }
    }

    private AlatMusik bentukAlat(ResultSet rs) throws SQLException {
        String kode = rs.getString("kode_alat");
        String nama = rs.getString("nama");
        String jenis = rs.getString("jenis");
        int tahun = rs.getInt("tahun_perolehan");
        String status = rs.getString("status");
        String utama = rs.getString("detail_utama");
        String sekunder = rs.getString("detail_sekunder");
        String seri = rs.getString("nomor_seri");
        String lokasi = rs.getString("lokasi_studio");

        AlatMusik hasil;
        switch (jenis) {
            case "Gitar" -> {
                boolean senarLengkap = Boolean.parseBoolean(sekunder);
                hasil = new Gitar(kode, nama, tahun, utama, senarLengkap, seri, lokasi);
            }
            case "Keyboard" -> {
                int tuts = parseIntAman(utama, 88);
                int hari = parseIntAman(sekunder, 0);
                hasil = new Keyboard(kode, nama, tahun, tuts, hari, seri, lokasi);
            }
            case "DrumSet" -> {
                int bagian = parseIntAman(utama, 5);
                int stickSiap = 2;
                int minStick = 2;
                if (sekunder != null && sekunder.contains("/")) {
                    String[] parts = sekunder.split("/");
                    stickSiap = parseIntAman(parts[0], 2);
                    minStick = parseIntAman(parts[1], 2);
                }
                hasil = new DrumSet(kode, nama, tahun, bagian, stickSiap, minStick, seri, lokasi);
            }
            default -> hasil = new Gitar(kode, nama, tahun, "Akustik", true, seri, lokasi);
        }
        hasil.setStatus(status);
        return hasil;
    }

    private int parseIntAman(String teks, int bawaan) {
        try {
            return Integer.parseInt(teks.trim());
        } catch (Exception e) {
            return bawaan;
        }
    }
}