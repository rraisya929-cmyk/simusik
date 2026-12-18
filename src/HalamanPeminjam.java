import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;

public class HalamanPeminjam extends JFrame {

    private final Color BG_GELAP = new Color(11, 19, 36);
    private final Color BG_PANEL = new Color(17, 29, 53);
    private final Color CYAN     = new Color(34, 211, 238);
    private final Color HIJAU    = new Color(16, 185, 129);
    private final Color MERAH    = new Color(239, 68, 68);

    private final String namaPeminjam;
    private final DefaultTableModel modelKatalog;
    private final DefaultTableModel modelDipinjam;
    private final JComboBox<String> cmbAlatTersedia;

    public HalamanPeminjam(String namaPeminjam) {
        this.namaPeminjam = (namaPeminjam == null || namaPeminjam.trim().isEmpty())
                ? "Peminjam"
                : namaPeminjam.trim();

        setTitle("SIMUSIK - Halaman Peminjam (" + this.namaPeminjam + ")");
        setSize(1020, 620);
        setMinimumSize(new Dimension(840, 540));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_GELAP);

        // Header atas
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG_PANEL);
        top.setBorder(new CompoundBorder(
                new MatteBorder(0, 0, 2, 0, CYAN),
                new EmptyBorder(12, 20, 12, 20)
        ));

        JLabel judul = new JLabel("HALAMAN PEMINJAM - " + this.namaPeminjam.toUpperCase());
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

        // Tab 1: Pinjam Alat
        JPanel tabPinjam = new JPanel(new BorderLayout(14, 14));
        tabPinjam.setBackground(BG_GELAP);
        tabPinjam.setBorder(new EmptyBorder(14, 18, 14, 18));

        modelKatalog = createReadOnlyModel(
                new String[]{"Kode", "Nama Alat", "Jenis", "Tarif/Hari", "Status"}
        );
        JTable tabelKatalog = new JTable(modelKatalog);
        tabelKatalog.setRowHeight(28);
        tabelKatalog.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel formPinjam = new JPanel(new GridLayout(5, 2, 8, 8));
        formPinjam.setBackground(BG_PANEL);
        formPinjam.setBorder(new EmptyBorder(12, 12, 12, 12));

        JTextField txtNim = new JTextField("2505181092");
        cmbAlatTersedia = new JComboBox<>();
        JTextField txtTglP = new JTextField(LocalDate.now().toString());
        JTextField txtTglK = new JTextField(LocalDate.now().plusDays(1).toString());
        JButton btnPinjam = new JButton("PINJAM ALAT");
        styleButton(btnPinjam, CYAN, BG_GELAP);
        btnPinjam.setFont(new Font("Segoe UI", Font.BOLD, 13));

        formPinjam.add(labelPutih("NIM / HP:"));
        formPinjam.add(txtNim);
        formPinjam.add(labelPutih("Pilih Alat:"));
        formPinjam.add(cmbAlatTersedia);
        formPinjam.add(labelPutih("Tgl Pinjam:"));
        formPinjam.add(txtTglP);
        formPinjam.add(labelPutih("Tgl Kembali:"));
        formPinjam.add(txtTglK);
        formPinjam.add(new JLabel());
        formPinjam.add(btnPinjam);

        // Sinkronkan pilihan dropdown saat baris katalog yang tersedia diklik
        tabelKatalog.getSelectionModel().addListSelectionListener((ListSelectionEvent e) -> {
            if (e.getValueIsAdjusting()) return;
            int row = tabelKatalog.getSelectedRow();
            if (row < 0) return;
            String status = String.valueOf(modelKatalog.getValueAt(row, 4));
            if (!"Tersedia".equalsIgnoreCase(status)) return;

            String kode = String.valueOf(modelKatalog.getValueAt(row, 0));
            for (int i = 0; i < cmbAlatTersedia.getItemCount(); i++) {
                String item = cmbAlatTersedia.getItemAt(i);
                if (item.startsWith(kode + " - ")) {
                    cmbAlatTersedia.setSelectedIndex(i);
                    break;
                }
            }
        });

        // Tab 2: Halaman Alat yang Dipinjam
        JPanel tabDipinjam = new JPanel(new BorderLayout(12, 12));
        tabDipinjam.setBackground(BG_GELAP);
        tabDipinjam.setBorder(new EmptyBorder(14, 18, 14, 18));

        modelDipinjam = createReadOnlyModel(
                new String[]{"ID", "Peminjam", "Kode Alat", "Nama Alat", "Tgl Pinjam", "Tgl Kembali", "Status"}
        );
        JTable tabelDipinjam = new JTable(modelDipinjam);
        tabelDipinjam.setRowHeight(28);
        tabelDipinjam.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelTombol.setBackground(BG_GELAP);

        JButton btnKembalikan = new JButton("Kembalikan Alat Terpilih");
        styleButton(btnKembalikan, HIJAU, BG_GELAP);
        btnKembalikan.setFont(new Font("Segoe UI", Font.BOLD, 13));
        panelTombol.add(btnKembalikan);

        btnPinjam.addActionListener(e -> {
            Object selected = cmbAlatTersedia.getSelectedItem();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Tidak ada alat yang tersedia saat ini!");
                return;
            }

            String nim = txtNim.getText().trim();
            String tglPStr = txtTglP.getText().trim();
            String tglKStr = txtTglK.getText().trim();

            if (nim.isEmpty()) {
                JOptionPane.showMessageDialog(this, "NIM / HP wajib diisi.");
                return;
            }

            try {
                LocalDate tglP = LocalDate.parse(tglPStr);
                LocalDate tglK = LocalDate.parse(tglKStr);
                if (tglK.isBefore(tglP)) {
                    JOptionPane.showMessageDialog(this, "Tanggal kembali tidak boleh lebih awal dari tanggal pinjam.");
                    return;
                }
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Format tanggal harus YYYY-MM-DD (contoh: " + LocalDate.now() + ").");
                return;
            }

            String dipilih = selected.toString();
            String[] pecah = dipilih.split(" - ", 2);
            String kode = pecah[0].trim();
            String nama = pecah.length > 1 ? pecah[1].trim() : kode;

            DataStudio.pinjamAlat(this.namaPeminjam, nim, kode, nama, tglPStr, tglKStr);
            refreshTabel();
            tabs.setSelectedIndex(1);
            JOptionPane.showMessageDialog(this, "Alat " + nama + " berhasil dipinjam!");
        });

        btnKembalikan.addActionListener(e -> {
            int row = tabelDipinjam.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Klik dulu salah satu baris alat di tabel!");
                return;
            }

            try {
                int id = Integer.parseInt(String.valueOf(modelDipinjam.getValueAt(row, 0)));
                String kode = String.valueOf(modelDipinjam.getValueAt(row, 2));
                String nama = String.valueOf(modelDipinjam.getValueAt(row, 3));
                DataStudio.kembalikanAlat(id, kode);
                refreshTabel();
                JOptionPane.showMessageDialog(this, "Alat " + nama + " berhasil dikembalikan!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID peminjaman tidak valid.");
            }
        });

        tabPinjam.add(new JScrollPane(tabelKatalog), BorderLayout.CENTER);
        tabPinjam.add(formPinjam, BorderLayout.SOUTH);

        tabDipinjam.add(new JScrollPane(tabelDipinjam), BorderLayout.CENTER);
        tabDipinjam.add(panelTombol, BorderLayout.SOUTH);

        tabs.addTab("Pinjam Alat", tabPinjam);
        tabs.addTab("Alat yang Dipinjam", tabDipinjam);
        tabs.addChangeListener(e -> refreshTabel());
        add(tabs, BorderLayout.CENTER);

        refreshTabel();
    }

    private DefaultTableModel createReadOnlyModel(String[] columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
    }

    private JLabel labelPutih(String teks) {
        JLabel label = new JLabel(teks);
        label.setForeground(Color.WHITE);
        return label;
    }

    private void styleButton(JButton button, Color bg, Color fg) {
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setOpaque(true);
    }

    private void refreshTabel() {
        String pilihanSebelumnya = (String) cmbAlatTersedia.getSelectedItem();

        modelKatalog.setRowCount(0);
        cmbAlatTersedia.removeAllItems();
        if (DataStudio.daftarAlat != null) {
            for (DataStudio.Alat a : DataStudio.daftarAlat) {
                if (a == null) continue;
                modelKatalog.addRow(new Object[]{a.kode, a.nama, a.jenis, "Rp " + a.tarif, a.status});
                if (a.status != null && "Tersedia".equalsIgnoreCase(a.status.trim())) {
                    cmbAlatTersedia.addItem(a.kode + " - " + a.nama);
                }
            }
        }

        if (pilihanSebelumnya != null) {
            for (int i = 0; i < cmbAlatTersedia.getItemCount(); i++) {
                if (pilihanSebelumnya.equals(cmbAlatTersedia.getItemAt(i))) {
                    cmbAlatTersedia.setSelectedIndex(i);
                    break;
                }
            }
        }

        modelDipinjam.setRowCount(0);
        if (DataStudio.daftarPinjam != null) {
            for (DataStudio.Pinjaman p : DataStudio.daftarPinjam) {
                if (p == null) continue;
                modelDipinjam.addRow(new Object[]{
                        p.id, p.peminjam, p.kodeAlat, p.namaAlat, p.tglPinjam, p.tglKembali, p.status
                });
            }
        }
    }
}
