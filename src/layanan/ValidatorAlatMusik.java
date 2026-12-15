package layanan;

import eksepsi.MusikException;
import model.AlatMusik;

public class ValidatorAlatMusik {

    public static void periksa(AlatMusik alat) throws MusikException {
        if (alat == null) {
            throw new MusikException("-", "Data alat musik tidak boleh kosong.");
        }
        if (alat.getKodeAlat() == null || alat.getKodeAlat().isBlank()) {
            throw new MusikException("-", "Kode alat musik wajib diisi.");
        }
        if (alat.getNama() == null || alat.getNama().isBlank()) {
            throw new MusikException(alat.getKodeAlat(), "Nama alat musik wajib diisi.");
        }
        if (alat.getTahunPerolehan() < 1950 || alat.getTahunPerolehan() > 2030) {
            throw new MusikException(alat.getKodeAlat(), "Tahun perolehan alat musik tidak valid.");
        }
    }
}