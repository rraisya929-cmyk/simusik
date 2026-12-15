package berkas;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import model.AlatMusik;

public class EksporLaporanMusik {

    public void tulisTeks(String namaBerkas, List<AlatMusik> daftar) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(namaBerkas))) {
            bw.write("=== LAPORAN INVENTARIS ALAT MUSIK STUDIO ===");
            bw.newLine();
            for (AlatMusik a : daftar) {
                bw.write(a.laporanRingkas());
                bw.newLine();
            }
        }
    }

    public void tulisCSV(String namaBerkas, List<AlatMusik> daftar) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(namaBerkas))) {
            bw.write("kode,nama,jenis,tahun,status");
            bw.newLine();
            for (AlatMusik a : daftar) {
                bw.write(String.join(",",
                        a.getKodeAlat(),
                        a.getNama(),
                        a.getJenis(),
                        String.valueOf(a.getTahunPerolehan()),
                        a.getStatus()));
                bw.newLine();
            }
        }
    }
}