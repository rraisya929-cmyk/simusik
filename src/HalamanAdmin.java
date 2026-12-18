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

    private final DefaultTableModel modelAlat;
    private final DefaultTableModel modelPinjam;

    public HalamanAdmin() {
        setTitle("SIMUSIK - Halaman Admin");
        setSize(1020, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_GELAP);

        // Header
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG_PANEL);
        top.setBorder(new CompoundBorder(
                new MatteBorder(0, 0, 2, 0, CYAN),
                new EmptyBorder(12, 20, 12, 20)
        ));

        JLabel judul = new JLabel("HALAMAN ADMIN - KELOLA ALAT & PEMINJAMAN");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 17));
        judul.setForeground(CYAN);

        JButton btnKeluar = new JButton("Keluar");
        styleButton(btnKeluar, MERAH, Color.WHITE);
        btnKeluar.addActionListener(e -> {
            new HalamanLogin().setVisible(true);
            dispose();
        });

        top.add(judul, BorderLayout.WEST);
        top.add(btnKeluar, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();

        // Tab 1: Kelola Alat Musik
        JPanel tabAlat = new JPanel(new BorderLayout(12, 12));
        tabAlat.setBackground(BG_GELAP);
        tabAlat.setBorder(new EmptyBorder(14, 18, 14, 18));

        JPanel form = new JPanel(new GridLayout(1, 5, 8, 8));
        form.setBackground(BG_PANEL);
        form.setBorder(new EmptyBorder(10, 10, 10, 10));

        JTextField txtKode = new JTextField("GTR-02");
        JTextField txtNama = new JTextField("Gibson Les Paul");
        JComboBox<String> cmbJenis = new JComboBox<>(new String[]{"Gitar", "Keyboard", "DrumSet", "Bass"});
        JTextField txtTarif = new JTextField("60000");
        JButton btnTambah = new JButton("+ Tambah Alat");
        styleButton(btnTambah, CYAN, BG_GELAP);

        form.add(txtKode);
        form.add(txtNama);
        form.add(cmbJenis);
        form.add(txtTarif);
        form.add(btnTambah);

        modelAlat = createReadOnlyModel(
                new String[]{"Kode", "Nama Alat", "Jenis", "Tarif/Hari", "Status"}
        );
        JTable tabelAlat = new JTable(modelAlat);
        tabelAlat.setRowHeight(28);
        tabelAlat.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JButton btnHapus = new JButton("Hapus Alat Terpilih");
        styleButton(btnHapus, MERAH, Color.WHITE);

        btnTambah.addActionListener(e -> {
            String kode = txtKode.getText().trim();
            String nama = txtNama.getText().trim();
            String jenis = String.valueOf(cmbJenis.getSelectedItem());
            String tarifText = txtTarif.getText().trim();

            if (kode.isEmpty() || nama.isEmpty() || tarifText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Kode, nama alat, dan tarif wajib diisi.");
                return;
            }

            int tarif;
            try {
                tarif = Integer.parseInt(tarifText);
                if (tarif < 0) {
                    JOptionPane.showMessageDialog(this, "Tarif tidak boleh negatif.");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Tarif harus berupa angka bulat.");
                return;
            }

            DataStudio.tambahAlat(kode, nama, jenis, tarif);
            txtKode.setText("");
            txtNama.setText("");
            txtTarif.setText("");
            refreshTabel();
            JOptionPane.showMessageDialog(this, "Alat berhasil ditambahkan.");
        });

        btnHapus.addActionListener(e -> {
            int row = tabelAlat.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Pilih alat yang ingin dihapus terlebih dahulu.");
                return;
            }

            String kode = String.valueOf(modelAlat.getValueAt(row, 0));
            String status = String.valueOf(modelAlat.getValueAt(row, 4));
            if ("Dipinjam".equalsIgnoreCase(status)) {
                JOptionPane.showMessageDialog(this, "Alat yang sedang dipinjam tidak bisa dihapus.");
                return;
            }

            int konfirmasi = JOptionPane.showConfirmDialog(
                    this,
                    "Hapus alat dengan kode " + kode + "?",
                    "Konfirmasi Hapus",
                    JOptionPane.YES_NO_OPTION
            );
            if (konfirmasi == JOptionPane.YES_OPTION) {
                DataStudio.hapusAlat(kode);
                refreshTabel();
            }
        });

        tabAlat.add(form, BorderLayout.NORTH);
        tabAlat.add(new JScrollPane(tabelAlat), BorderLayout.CENTER);
        tabAlat.add(btnHapus, BorderLayout.SOUTH);

        // Tab 2: Alat yang Dipinjam
        JPanel tabPinjam = new JPanel(new BorderLayout(12, 12));
        tabPinjam.setBackground(BG_GELAP);
        tabPinjam.setBorder(new EmptyBorder(14, 18, 14, 18));

        modelPinjam = createReadOnlyModel(new String[]{
                "ID", "Peminjam", "NIM", "Kode Alat", "Nama Alat", "Tgl Pinjam", "Tgl Kembali", "Status"
        });
        JTable tabelPinjam = new JTable(modelPinjam);
        tabelPinjam.setRowHeight(28);
        tabelPinjam.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JButton btnKembali = new JButton("Konfirmasi Pengembalian");
        styleButton(btnKembali, HIJAU, BG_GELAP);

        btnKembali.addActionListener(e -> {
            int row = tabelPinjam.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Pilih data peminjaman terlebih dahulu.");
                return;
            }

            try {
                int id = Integer.parseInt(String.valueOf(modelPinjam.getValueAt(row, 0)));
                String kode = String.valueOf(modelPinjam.getValueAt(row, 3));
                DataStudio.kembalikanAlat(id, kode);
                refreshTabel();
                JOptionPane.showMessageDialog(this, "Pengembalian berhasil dikonfirmasi.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID peminjaman tidak valid.");
            }
        });

        tabPinjam.add(new JScrollPane(tabelPinjam), BorderLayout.CENTER);
        tabPinjam.add(btnKembali, BorderLayout.SOUTH);

        tabs.addTab("Kelola Alat Musik", tabAlat);
        tabs.addTab("Alat yang Dipinjam", tabPinjam);
        tabs.addChangeListener(e -> refreshTabel());
        add(tabs, BorderLayout.CENTER);

        refreshTabel();
    }

    private DefaultTableModel createReadOnlyModel(String[] columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private void styleButton(JButton button, Color bg, Color fg) {
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setOpaque(true);
    }

    private void refreshTabel() {
        modelAlat.setRowCount(0);
        if (DataStudio.daftarAlat != null) {
            for (DataStudio.Alat a : DataStudio.daftarAlat) {
                modelAlat.addRow(new Object[]{a.kode, a.nama, a.jenis, "Rp " + a.tarif, a.status});
            }
        }

        modelPinjam.setRowCount(0);
        if (DataStudio.daftarPinjam != null) {
            for (DataStudio.Pinjaman p : DataStudio.daftarPinjam) {
                modelPinjam.addRow(new Object[]{
                        p.id, p.peminjam, p.nim, p.kodeAlat, p.namaAlat, p.tglPinjam, p.tglKembali, p.status
                });
            }
        }
    }
}
