package layanan;

import aturan.AturanDendaMusik;
import eksepsi.AlatMusikBelumSiapException;
import eksepsi.AlatMusikSedangDipinjamException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.AlatMusik;
import transaksi.DetailPinjamMusik;
import transaksi.PeminjamanMusik;

public class LayananPinjamStudio {

    private final List<PeminjamanMusik> riwayat = new ArrayList<>();

    public PeminjamanMusik pinjam(String idTransaksi, String namaPeminjam, AlatMusik alat,
            int jumlah, int batasHariPinjam, LocalDate tanggalPinjam)
            throws AlatMusikBelumSiapException, AlatMusikSedangDipinjamException {
        if (alat != null && "DIPINJAM".equalsIgnoreCase(alat.getStatus())) {
            throw new AlatMusikSedangDipinjamException(alat.getKodeAlat());
        }
        if (alat == null || !alat.siapDipinjam() || jumlah <= 0) {
            throw new AlatMusikBelumSiapException(alat != null ? alat.getKodeAlat() : "-");
        }

        alat.setStatus("DIPINJAM");
        PeminjamanMusik p = new PeminjamanMusik(idTransaksi, namaPeminjam, tanggalPinjam, batasHariPinjam);
        p.tambahDetail(new DetailPinjamMusik(alat, jumlah));
        riwayat.add(p);
        return p;
    }

    public void kembalikan(PeminjamanMusik peminjaman, LocalDate tanggalKembali) {
        if (peminjaman == null) {
            return;
        }
        peminjaman.setTanggalKembali(tanggalKembali);
        for (DetailPinjamMusik d : peminjaman.getDetail()) {
            if (d.getAlat() != null) {
                d.getAlat().setStatus("TERSEDIA");
            }
        }
    }

    public long hitungDenda(PeminjamanMusik peminjaman, AturanDendaMusik aturan, LocalDate tanggalAcuan) {
        if (peminjaman == null || aturan == null) {
            return 0L;
        }
        long terlambat = peminjaman.hitungHariTerlambat(tanggalAcuan);
        return aturan.hitungDenda(terlambat);
    }

    public List<PeminjamanMusik> semuaRiwayat() {
        return new ArrayList<>(riwayat);
    }
}