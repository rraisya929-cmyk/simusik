package model;

public class Gitar extends AlatMusik implements Terlacak {

    private static final long serialVersionUID = 1L;

    private String tipeGitar; // Elektrik, Akustik, Bass
    private boolean senarLengkap;
    private String nomorSeri;
    private String lokasiStudio;

    public Gitar(String kodeAlat, String nama, int tahunPerolehan,
            String tipeGitar, boolean senarLengkap, String nomorSeri, String lokasiStudio) {
        super(kodeAlat, nama, tahunPerolehan);
        this.tipeGitar = tipeGitar;
        this.senarLengkap = senarLengkap;
        this.nomorSeri = nomorSeri;
        this.lokasiStudio = lokasiStudio;
    }

    public Gitar(String kodeAlat, String nama, int tahunPerolehan,
            String tipeGitar, boolean senarLengkap) {
        this(kodeAlat, nama, tahunPerolehan, tipeGitar, senarLengkap, "-", "Studio A");
    }

    @Override
    public boolean siapDipinjam() {
        if ("DIPINJAM".equalsIgnoreCase(status) || "RUSAK".equalsIgnoreCase(status)) {
            return false;
        }
        return senarLengkap;
    }

    @Override
    public String deskripsi() {
        return super.deskripsi() + " | " + tipeGitar + " | Senar: " + (senarLengkap ? "Lengkap" : "Kurang");
    }

    @Override
    public String nomorSeri() {
        return nomorSeri;
    }

    @Override
    public String lokasiStudio() {
        return lokasiStudio;
    }

    public String getTipeGitar() {
        return tipeGitar;
    }

    public boolean isSenarLengkap() {
        return senarLengkap;
    }

    public String getNomorSeri() {
        return nomorSeri;
    }

    public String getLokasiStudio() {
        return lokasiStudio;
    }
}