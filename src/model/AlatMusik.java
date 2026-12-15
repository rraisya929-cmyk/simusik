package model;

import java.io.Serializable;

public abstract class AlatMusik implements Serializable {

    private static final long serialVersionUID = 1L;

    protected String kodeAlat;
    protected String nama;
    protected int tahunPerolehan;
    protected String status = "TERSEDIA";

    public AlatMusik(String kodeAlat, String nama, int tahunPerolehan) {
        this.kodeAlat = kodeAlat;
        this.nama = nama;
        this.tahunPerolehan = tahunPerolehan;
    }

    public String getKodeAlat() {
        return kodeAlat;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getTahunPerolehan() {
        return tahunPerolehan;
    }

    public String getJenis() {
        return getClass().getSimpleName();
    }

    public String getStatus() {
        if (status != null && !status.isBlank()) {
            return status;
        }
        return siapDipinjam() ? "TERSEDIA" : "TIDAK SIAP";
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public abstract boolean siapDipinjam();

    public String deskripsi() {
        return kodeAlat + " - " + nama + " (" + tahunPerolehan + ")";
    }

    public String laporanRingkas() {
        String kondisi = siapDipinjam() ? "SIAP" : "TIDAK SIAP";
        return String.format("%-8s %-22s %-10s %s", kodeAlat, nama, kondisi, getStatus());
    }
}