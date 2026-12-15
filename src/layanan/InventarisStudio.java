package layanan;

import berkas.EksporLaporanMusik;
import berkas.PenyimpanBerkasMusik;
import eksepsi.MusikException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.AlatMusik;
import pembanding.UrutStatusLaluNamaMusik;

public class InventarisStudio {

    private final Map<String, AlatMusik> dataAlat = new HashMap<>();

    public void tambah(AlatMusik alat) throws MusikException {
        ValidatorAlatMusik.periksa(alat);
        dataAlat.put(alat.getKodeAlat(), alat);
    }

    public AlatMusik cariKode(String kodeAlat) {
        return dataAlat.get(kodeAlat);
    }

    public List<AlatMusik> semuaAlat() {
        return new ArrayList<>(dataAlat.values());
    }

    public int hitungSiapDipinjam() {
        int jumlah = 0;
        for (AlatMusik a : dataAlat.values()) {
            if (a.siapDipinjam()) {
                jumlah++;
            }
        }
        return jumlah;
    }

    public List<AlatMusik> urut(Comparator<AlatMusik> pembanding) {
        List<AlatMusik> salinan = new ArrayList<>(dataAlat.values());
        salinan.sort(pembanding);
        return salinan;
    }

    public List<AlatMusik> urutBawaan() {
        return urut(new UrutStatusLaluNamaMusik());
    }

    public void hapus(String kodeAlat) {
        if (kodeAlat != null) {
            dataAlat.remove(kodeAlat);
        }
    }

    public void simpanKeBerkas(String namaBerkas) throws IOException {
        new PenyimpanBerkasMusik(namaBerkas).simpan(semuaAlat());
    }

    public void muatDariBerkas(String namaBerkas) throws IOException, ClassNotFoundException {
        List<AlatMusik> muatan = new PenyimpanBerkasMusik(namaBerkas).muat();
        dataAlat.clear();
        for (AlatMusik a : muatan) {
            if (a != null && a.getKodeAlat() != null) {
                dataAlat.put(a.getKodeAlat(), a);
            }
        }
    }

    public void eksporCSV(String namaBerkas) throws IOException {
        new EksporLaporanMusik().tulisCSV(namaBerkas, semuaAlat());
    }

    public void eksporTeks(String namaBerkas) throws IOException {
        new EksporLaporanMusik().tulisTeks(namaBerkas, semuaAlat());
    }
}