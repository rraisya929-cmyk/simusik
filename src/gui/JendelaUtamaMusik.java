package gui;

import eksepsi.MusikException;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.IOException;
import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import model.AlatMusik;
import transaksi.PeminjamanMusik;

public class JendelaUtamaMusik extends JFrame {

    private final KontrolStudioMusik kontrol = new KontrolStudioMusik();
    private final ModelTabelAlatMusik modelTabel = new ModelTabelAlatMusik();
    private final JTable tabel = new JTable(modelTabel);
    private final JLabel lblRingkasan = new JLabel();

    public JendelaUtamaMusik() {
        super("SIMUSIK - Sistem Informasi Peminjaman Alat Musik Studio");
        initUI();
        muatUlangTabel();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 460);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel panelAtas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnTambah = new JButton("Tambah Alat");
        JButton btnPinjam = new JButton("Pinjam Alat");
        JButton btnKembali = new JButton("Kembalikan Alat");
        JButton btnEkspor = new JButton("Ekspor CSV");

        panelAtas.add(btnTambah);
        panelAtas.add(btnPinjam);
        panelAtas.add(btnKembali);
        panelAtas.add(btnEkspor);

        btnTambah.addActionListener(e -> aksiTambah());
        btnPinjam.addActionListener(e -> aksiPinjam());
        btnKembali.addActionListener(e -> aksiKembali());
        btnEkspor.addActionListener(e -> aksiEkspor());

        add(panelAtas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(lblRingkasan, BorderLayout.SOUTH);
    }

    private void muatUlangTabel() {
        modelTabel.setData(kontrol.getInventaris().urutBawaan());
        int total = kontrol.getInventaris().semuaAlat().size();
        int siap = kontrol.getInventaris().hitungSiapDipinjam();
        lblRingkasan.setText("  Total Alat: " + total + " | Siap Dipinjam: " + siap);
    }

    private void aksiTambah() {
        DialogAlatMusik dialog = new DialogAlatMusik(this);
        dialog.setVisible(true);
        AlatMusik baru = dialog.getHasilAlat();
        if (baru != null) {
            try {
                kontrol.tambahAlat(baru);
                muatUlangTabel();
            } catch (MusikException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Gagal Menambah", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void aksiPinjam() {
        int baris = tabel.getSelectedRow();
        AlatMusik terpilih = modelTabel.getAt(baris);
        if (terpilih == null) {
            JOptionPane.showMessageDialog(this, "Pilih satu alat musik pada tabel terlebih dahulu.");
            return;
        }
        String peminjam = JOptionPane.showInputDialog(this, "Nama Peminjam / Band:");
        if (peminjam == null || peminjam.isBlank()) {
            return;
        }
        try {
            PeminjamanMusik trx = kontrol.pinjamAlat(peminjam.trim(), terpilih, 3);
            muatUlangTabel();
            JOptionPane.showMessageDialog(this, "Berhasil dipinjam. ID: " + trx.getIdTransaksi());
        } catch (MusikException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Peminjaman Ditolak", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void aksiKembali() {
        if (kontrol.getLayananPinjam().semuaRiwayat().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Belum ada transaksi peminjaman aktif.");
            return;
        }
        PeminjamanMusik terakhir = kontrol.getLayananPinjam()
                .semuaRiwayat()
                .get(kontrol.getLayananPinjam().semuaRiwayat().size() - 1);
        long denda = kontrol.kembalikanAlat(terakhir, LocalDate.now().plusDays(1));
        muatUlangTabel();
        JOptionPane.showMessageDialog(this,
                "Pengembalian " + terakhir.getIdTransaksi() + " dicatat. Denda: Rp " + denda);
    }

    private void aksiEkspor() {
        try {
            kontrol.eksporCSV("laporan_alat_musik.csv");
            JOptionPane.showMessageDialog(this, "Berhasil mengekspor laporan_alat_musik.csv");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Gagal ekspor: " + ex.getMessage());
        }
    }
}