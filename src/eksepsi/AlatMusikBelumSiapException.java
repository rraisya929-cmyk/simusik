package eksepsi;

public class AlatMusikBelumSiapException extends MusikException {

    private static final long serialVersionUID = 1L;

    public AlatMusikBelumSiapException(String kodeAlat) {
        super(kodeAlat, "Alat musik dengan kode " + kodeAlat + " belum siap dipinjam.");
    }
}