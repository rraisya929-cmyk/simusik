package model;

public class Keyboard extends AlatMusik implements Kalibrasiable, Terlacak {

    private static final long serialVersionUID = 1L;

    private int jumlahTuts;
    private int hariSejakKalibrasi;
    private String nomorSeri;
    private String lokasiStudio;

    public Keyboard(String kodeAlat, String nama, int tahunPerolehan,
            int jumlahTuts, int hariSejakKalibrasi, String nomorSeri, String lokasiStudio) {
        super(kodeAlat, nama, tahunPerolehan);
        this.jumlahTuts = jumlahTuts;
        this.hariSejakKalibrasi = hariSejakKalibrasi;
        this.nomorSeri = nomorSeri;
        this.lokasiStudio = lokasiStudio;
    }

    public Keyboard(String kodeAlat, String nama, int tahunPerolehan,
            int jumlahTuts, int hariSejakKalibrasi) {
        this(kodeAlat, nama, tahunPerolehan, jumlahTuts, hariSejakKalibrasi, "-", "Studio B");
    }

    @Override
    public boolean perluKalibrasi() {
        return hariSejakKalibrasi > 90;
    }

    @Override
    public String statusKalibrasi() {
        return perluKalibrasi()
                ? "PERLU KALIBRASI (" + hariSejakKalibrasi + " hari)"
                : "TERKALIBRASI (" + hariSejakKalibrasi + " hari)";
    }

    @Override
    public boolean siapDipinjam() {
        if ("DIPINJAM".equalsIgnoreCase(status) || "RUSAK".equalsIgnoreCase(status)) {
            return false;
        }
        return !perluKalibrasi();
    }

    @Override
    public String deskripsi() {
        return super.deskripsi() + " | " + jumlahTuts + " tuts | " + statusKalibrasi();
    }

    @Override
    public String nomorSeri() {
        return nomorSeri;
    }

    @Override
    public String lokasiStudio() {
        return lokasiStudio;
    }

    public int getJumlahTuts() {
        return jumlahTuts;
    }

    public int getHariSejakKalibrasi() {
        return hariSejakKalibrasi;
    }
}