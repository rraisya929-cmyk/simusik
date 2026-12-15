package model;

public class DrumSet extends AlatMusik implements Terlacak {

    private static final long serialVersionUID = 1L;

    private int jumlahBagian;
    private int jumlahStickSiap;
    private int minimumStick;
    private String nomorSeri;
    private String lokasiStudio;

    public DrumSet(String kodeAlat, String nama, int tahunPerolehan,
            int jumlahBagian, int jumlahStickSiap, int minimumStick,
            String nomorSeri, String lokasiStudio) {
        super(kodeAlat, nama, tahunPerolehan);
        this.jumlahBagian = jumlahBagian;
        this.jumlahStickSiap = jumlahStickSiap;
        this.minimumStick = minimumStick;
        this.nomorSeri = nomorSeri;
        this.lokasiStudio = lokasiStudio;
    }

    public DrumSet(String kodeAlat, String nama, int tahunPerolehan,
            int jumlahBagian, int jumlahStickSiap, int minimumStick) {
        this(kodeAlat, nama, tahunPerolehan, jumlahBagian, jumlahStickSiap, minimumStick, "-", "Studio Utama");
    }

    @Override
    public boolean siapDipinjam() {
        if ("DIPINJAM".equalsIgnoreCase(status) || "RUSAK".equalsIgnoreCase(status)) {
            return false;
        }
        return jumlahStickSiap >= minimumStick;
    }

    @Override
    public String deskripsi() {
        return super.deskripsi() + " | " + jumlahBagian + " pcs | Stick: " + jumlahStickSiap + "/" + minimumStick;
    }

    @Override
    public String nomorSeri() {
        return nomorSeri;
    }

    @Override
    public String lokasiStudio() {
        return lokasiStudio;
    }

    public int getJumlahBagian() {
        return jumlahBagian;
    }

    public int getJumlahStickSiap() {
        return jumlahStickSiap;
    }

    public int getMinimumStick() {
        return minimumStick;
    }

    public String getNomorSeri() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public String getLokasiStudio() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}