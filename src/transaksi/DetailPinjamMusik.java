package transaksi;

import java.io.Serializable;
import model.AlatMusik;

public class DetailPinjamMusik implements Serializable {

    private static final long serialVersionUID = 1L;

    private final AlatMusik alat;
    private final int jumlah;

    public DetailPinjamMusik(AlatMusik alat, int jumlah) {
        this.alat = alat;
        this.jumlah = jumlah;
    }

    public AlatMusik getAlat() {
        return alat;
    }

    public int getJumlah() {
        return jumlah;
    }
}