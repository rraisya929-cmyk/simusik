import java.awt.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

public class HalamanPeminjam extends JFrame {

    private final Color BG_GELAP = new Color(11, 19, 36);
    private final Color BG_PANEL = new Color(17, 29, 53);
    private final Color CYAN     = new Color(34, 211, 238);
    private final Color HIJAU    = new Color(16, 185, 129);
    private final Color MERAH    = new Color(239, 68, 68);

    private final String namaPeminjam;
    private DefaultTableModel modelKatalog;
    private DefaultTableModel modelDipinjam;
    private JComboBox<String> cmbAlatTersedia;

    public HalamanPeminjam(String namaPeminjam) {
        this.namaPeminjam = namaPeminjam;

        setTitle("SIMUSIK - Halaman Peminjam (" + namaPeminjam + ")");
        setSize(1020, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_GELAP);

        // Header atas
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG_PANEL);
        top.setBorder(new CompoundBorder(new MatteBorder(0, 0, 2, 0, CYAN), new EmptyBorder(12, 20, 12, 20)));
        JLabel judul = new JLabel("HALAMAN PEMINJAM - " + namaPeminjam.toUpperCase());
        judul.setFont(new Font("Segoe UI", Font.BOLD, 17));
        judul.setForeground(CYAN);

        JButton btnKeluar = new JButton("Keluar");
        btnKeluar.setBackground(MERAH);
        btnKeluar.setForeground(Color.WHITE);
        btnKeluar.setFocusPainted(false);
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

        modelKatalog = new DefaultTableModel(new String[]{"Kode", "Nama Alat", "Jenis", "Tarif/Hari", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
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
        btnPinjam.setBackground(CYAN);
        btnPinjam.setForeground(BG_GELAP);
        btnPinjam.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnPinjam.setFocusPainted(false);

        formPinjam.add(new JLabel("<html><font color='white'>NIM / HP:</font></html>"));
        formPinjam.add(txtNim);
        formPinjam.add(new JLabel("<html><font color='white'>Pilih Alat:</font></html>"));
        formPinjam.add(cmbAlatTersedia);
        formPinjam.add(new JLabel("<html><font color='white'>Tgl Pinjam:</font></html>"));
        formPinjam.add(txtTglP);
        formPinjam.add(new JLabel("<html><font color='white'>Tgl Kembali:</font></html>"));
        formPinjam.add(txtTglK);
        formPinjam.add(new JLabel(""));
        formPinjam.add(btnPinjam);

        // Tab 2: Halaman Alat yang Dipinjam
        JPanel tabDipinjam = new JPanel(new BorderLayout(12, 12));
        tabDipinjam.setBackground(BG_GELAP);
        tabDipinjam.setBorder(new EmptyBorder(14, 18, 14, 18));

        modelDipinjam = new DefaultTableModel(
                new String[]{"ID", "Peminjam", "Kode Alat", "Nama Alat", "Tgl Pinjam", "Tgl Kembali", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        JTable tabelDipinjam = new JTable(modelDipinjam);
        tabelDipinjam.setRowHeight(28);
        tabelDipinjam.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelTombol.setBackground(BG_GELAP);

        JButton btnKembalikan = new JButton("Kembalikan Alat Terpilih");
        btnKembalikan.setBackground(HIJAU);
        btnKembalikan.setForeground(BG_GELAP);
        btnKembalikan.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnKembalikan.setFocusPainted(false);
        panelTombol.add(btnKembalikan);

        btnPinjam.addActionListener(e -> {
            if (cmbAlatTersedia.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Tidak ada alat yang tersedia saat ini!");
                return;
            }
            String dipilih = cmbAlatTersedia.getSelectedItem().toString();
            String[] pecah = dipilih.split(" - ", 2);
            String kode = pecah[0].trim();
            String nama = pecah.length > 1 ? pecah[1].trim() : kode;

            DataStudio.pinjamAlat(
                    namaPeminjam,
                    txtNim.getText().trim(),
                    kode,
                    nama,
                    txtTglP.getText().trim(),
                    txtTglK.getText().trim()
            );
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
            int id = Integer.parseInt(modelDipinjam.getValueAt(row, 0).toString());
            String kode = modelDipinjam.getValueAt(row, 2).toString();
            String nama = modelDipinjam.getValueAt(row, 3).toString();
            DataStudio.kembalikanAlat(id, kode);
            refreshTabel();
            JOptionPane.showMessageDialog(this, "Alat " + nama + " berhasil dikembalikan!");
        });

        tabPinjam.add(new JScrollPane(tabelKatalog), BorderLayout.CENTER);
        tabPinjam.add(formPinjam, BorderLayout.SOUTH);

        tabDipinjam.add(new JScrollPane(tabelDipinjam), BorderLayout.CENTER);
        tabDipinjam.add(panelTombol, BorderLayout.SOUTH);

        tabs.addTab("Pinjam Alat", tabPinjam);
        tabs.addTab("Alat yang Dipinjam", tabDipinjam);
        add(tabs, BorderLayout.CENTER);

        refreshTabel();
    }

    private void refreshTabel() {
        modelKatalog.setRowCount(0);
        cmbAlatTersedia.removeAllItems();
        for (DataStudio.Alat a : DataStudio.daftarAlat) {
            modelKatalog.addRow(new Object[]{a.kode, a.nama, a.jenis, "Rp " + a.tarif, a.status});
            if ("Tersedia".equalsIgnoreCase(a.status)) {
                cmbAlatTersedia.addItem(a.kode + " - " + a.nama);
            }
        }

        modelDipinjam.setRowCount(0);
        for (DataStudio.Pinjaman p : DataStudio.daftarPinjam) {
            modelDipinjam.addRow(new Object[]{p.id, p.peminjam, p.kodeAlat, p.namaAlat, p.tglPinjam, p.tglKembali, p.status});
        }
    }
}