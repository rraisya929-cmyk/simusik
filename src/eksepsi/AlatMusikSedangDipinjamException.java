package eksepsi;

public class AlatMusikSedangDipinjamException extends MusikException {

    private static final long serialVersionUID = 1L;

    public AlatMusikSedangDipinjamException(String kodeAlat) {
        super(kodeAlat, "Alat musik dengan kode " + kodeAlat + " sedang dipinjam.");
    }
}