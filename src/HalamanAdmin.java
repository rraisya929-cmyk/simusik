import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

public class HalamanAdmin extends JFrame {

    private final Color BG_GELAP = new Color(11, 19, 36);
    private final Color BG_PANEL = new Color(17, 29, 53);
    private final Color CYAN     = new Color(34, 211, 238);
    private final Color HIJAU    = new Color(16, 185, 129);
    private final Color MERAH    = new Color(239, 68, 68);

    private DefaultTableModel modelAlat;
    private DefaultTableModel modelPinjam;

    public HalamanAdmin() {
        setTitle("SIMUSIK - Halaman Admin");
        setSize(1020, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_GELAP);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG_PANEL);
        top.setBorder(new CompoundBorder(new MatteBorder(0, 0, 2, 0, CYAN), new EmptyBorder(12, 20, 12, 20)));
        JLabel judul = new JLabel("HALAMAN ADMIN - KELOLA ALAT & PEMINJAMAN");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 17));
        judul.setForeground(CYAN);

        JButton btnKeluar = new JButton("Keluar");
        btnKeluar.setBackground(MERAH);
        btnKeluar.setForeground(Color.WHITE);
        btnKeluar.addActionListener(e -> {
            new HalamanLogin().setVisible(true);
            dispose();
        });

        top.add(judul, BorderLayout.WEST);
        top.add(btnKeluar, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();

        JPanel tabAlat = new JPanel(new BorderLayout(12, 12));
        tabAlat.setBackground(BG_GELAP);
        tabAlat.setBorder(new EmptyBorder(14, 18, 14, 18));

        JPanel form = new JPanel(new GridLayout(1, 5, 8, 8));
        form.setBackground(BG_PANEL);
        form.setBorder(new EmptyBorder(10, 10, 10, 10));

        JTextField txtKode  = new JTextField("GTR-02");
        JTextField txtNama  = new JTextField("Gibson Les Paul");
        JComboBox<String> cmbJenis = new JComboBox<>(new String[]{"Gitar", "Keyboard", "DrumSet", "Bass"});
        JTextField txtTarif = new JTextField("60000");
        JButton btnTambah = new JButton("+ Tambah Alat");
        btnTambah.setBackground(CYAN);
        btnTambah.setForeground(BG_GELAP);

        form.add(txtKode);
        form.add(txtNama);
        form.add(cmbJenis);
        form.add(txtTarif);
        form.add(btnTambah);

        modelAlat = new DefaultTableModel(new String[]{"Kode", "Nama Alat", "Jenis", "Tarif/Hari", "Status"}, 0);
        JTable tabelAlat = new JTable(modelAlat);
        tabelAlat.setRowHeight(28);

        JButton btnHapus = new JButton("Hapus Alat Terpilih");
        btnHapus.setBackground(MERAH);
        btnHapus.setForeground(Color.WHITE);

        btnTambah.addActionListener(e -> {
            DataStudio.tambahAlat(
                    txtKode.getText().trim(),
                    txtNama.getText().trim(),
                    cmbJenis.getSelectedItem().toString(),
                    Integer.parseInt(txtTarif.getText().trim())
            );
            refreshTabel();
        });

        btnHapus.addActionListener(e -> {
            int row = tabelAlat.getSelectedRow();
            if (row >= 0) {
                DataStudio.hapusAlat(modelAlat.getValueAt(row, 0).toString());
                refreshTabel();
            }
        });

        tabAlat.add(form, BorderLayout.NORTH);
        tabAlat.add(new JScrollPane(tabelAlat), BorderLayout.CENTER);
        tabAlat.add(btnHapus, BorderLayout.SOUTH);

        JPanel tabPinjam = new JPanel(new BorderLayout(12, 12));
        tabPinjam.setBackground(BG_GELAP);
        tabPinjam.setBorder(new EmptyBorder(14, 18, 14, 18));

        modelPinjam = new DefaultTableModel(
                new String[]{"ID", "Peminjam", "NIM", "Kode Alat", "Nama Alat", "Tgl Pinjam", "Tgl Kembali", "Status"}, 0);
        JTable tabelPinjam = new JTable(modelPinjam);
        tabelPinjam.setRowHeight(28);

        JButton btnKembali = new JButton("Konfirmasi Pengembalian");
        btnKembali.setBackground(HIJAU);
        btnKembali.setForeground(BG_GELAP);

        btnKembali.addActionListener(e -> {
            int row = tabelPinjam.getSelectedRow();
            if (row >= 0) {
                int id = Integer.parseInt(modelPinjam.getValueAt(row, 0).toString());
                String kode = modelPinjam.getValueAt(row, 3).toString();
                DataStudio.kembalikanAlat(id, kode);
                refreshTabel();
            }
        });

        tabPinjam.add(new JScrollPane(tabelPinjam), BorderLayout.CENTER);
        tabPinjam.add(btnKembali, BorderLayout.SOUTH);

        tabs.addTab("Kelola Alat Musik", tabAlat);
        tabs.addTab("Alat yang Dipinjam", tabPinjam);
        add(tabs, BorderLayout.CENTER);

        refreshTabel();
    }

    private void refreshTabel() {
        modelAlat.setRowCount(0);
        for (DataStudio.Alat a : DataStudio.daftarAlat) {
            modelAlat.addRow(new Object[]{a.kode, a.nama, a.jenis, "Rp " + a.tarif, a.status});
        }

        modelPinjam.setRowCount(0);
        for (DataStudio.Pinjaman p : DataStudio.daftarPinjam) {
            modelPinjam.addRow(new Object[]{p.id, p.peminjam, p.nim, p.kodeAlat, p.namaAlat, p.tglPinjam, p.tglKembali, p.status});
        }
    }
}