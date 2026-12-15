package eksepsi;

public class MusikException extends Exception {

    private static final long serialVersionUID = 1L;
    private final String kodeAlat;

    public MusikException(String kodeAlat, String pesan) {
        super(pesan);
        this.kodeAlat = kodeAlat;
    }

    public String getKodeAlat() {
        return kodeAlat;
    }
}