package transaksi;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PeminjamanMusik implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String idTransaksi;
    private final String namaPeminjam;
    private final LocalDate tanggalPinjam;
    private final int batasHariPinjam;
    private LocalDate tanggalKembali;
    private final List<DetailPinjamMusik> detail = new ArrayList<>();

    public PeminjamanMusik(String idTransaksi, String namaPeminjam, LocalDate tanggalPinjam, int batasHariPinjam) {
        this.idTransaksi = idTransaksi;
        this.namaPeminjam = namaPeminjam;
        this.tanggalPinjam = tanggalPinjam;
        this.batasHariPinjam = batasHariPinjam;
    }

    public void tambahDetail(DetailPinjamMusik item) {
        if (item != null) {
            detail.add(item);
        }
    }

    public List<DetailPinjamMusik> getDetail() {
        return Collections.unmodifiableList(detail);
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }

    public String getNamaPeminjam() {
        return namaPeminjam;
    }

    public LocalDate getTanggalPinjam() {
        return tanggalPinjam;
    }

    public LocalDate getTanggalJatuhTempo() {
        return tanggalPinjam.plusDays(batasHariPinjam);
    }

    public LocalDate getTanggalKembali() {
        return tanggalKembali;
    }

    public void setTanggalKembali(LocalDate tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

    public boolean sudahKembali() {
        return tanggalKembali != null;
    }

    public long hitungHariTerlambat(LocalDate tanggalAcuan) {
        LocalDate patokan = sudahKembali() ? tanggalKembali : tanggalAcuan;
        long selisih = ChronoUnit.DAYS.between(getTanggalJatuhTempo(), patokan);
        return Math.max(0L, selisih);
    }

    public boolean terlambat(LocalDate tanggalAcuan) {
        return hitungHariTerlambat(tanggalAcuan) > 0;
    }
}