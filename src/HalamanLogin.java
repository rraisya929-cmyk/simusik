import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class HalamanLogin extends JFrame {

    private final Color BG_GELAP = new Color(11, 19, 36);
    private final Color BG_PANEL = new Color(17, 29, 53);
    private final Color BG_KARTU = new Color(24, 39, 69);
    private final Color BG_INPUT = new Color(28, 45, 78);
    private final Color CYAN     = new Color(34, 211, 238);
    private final Color PUTIH    = new Color(241, 245, 249);
    private final Color REDUP    = new Color(148, 163, 184);

    public HalamanLogin() {
        setTitle("SIMUSIK - Masuk");
        setSize(980, 580);
        setMinimumSize(new Dimension(820, 520));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 2));

        // Panel Kiri
        JPanel kiri = new JPanel();
        kiri.setBackground(BG_GELAP);
        kiri.setLayout(new BoxLayout(kiri, BoxLayout.Y_AXIS));
        kiri.setBorder(new EmptyBorder(55, 45, 40, 40));

        JLabel judul = new JLabel("SIMUSIK STUDIO");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 34));
        judul.setForeground(CYAN);
        judul.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sub = new JLabel("Sistem Peminjaman Alat Musik Studio");
        sub.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sub.setForeground(PUTIH);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel grid = new JPanel(new GridLayout(2, 2, 14, 14));
        grid.setBackground(BG_GELAP);
        grid.setMaximumSize(new Dimension(420, 180));
        grid.setAlignmentX(Component.LEFT_ALIGNMENT);

        int total = 0;
        int tersedia = 0;
        int dipinjam = 0;
        if (DataStudio.daftarAlat != null) {
            total = DataStudio.daftarAlat.size();
            for (DataStudio.Alat a : DataStudio.daftarAlat) {
                if (a == null || a.status == null) continue;
                if ("Tersedia".equalsIgnoreCase(a.status.trim())) tersedia++;
                if ("Dipinjam".equalsIgnoreCase(a.status.trim())) dipinjam++;
            }
        }

        grid.add(kotakStat(String.valueOf(total), "Total Alat"));
        grid.add(kotakStat(String.valueOf(tersedia), "Tersedia"));
        grid.add(kotakStat(String.valueOf(dipinjam), "Dipinjam"));
        grid.add(kotakStat("2", "Role (Admin & User)"));

        kiri.add(judul);
        kiri.add(Box.createVerticalStrut(6));
        kiri.add(sub);
        kiri.add(Box.createVerticalStrut(28));
        kiri.add(grid);

        // Panel Kanan
        JPanel kanan = new JPanel();
        kanan.setBackground(BG_PANEL);
        kanan.setLayout(new BoxLayout(kanan, BoxLayout.Y_AXIS));
        kanan.setBorder(new EmptyBorder(55, 55, 40, 55));

        JLabel lblMasuk = new JLabel("Masuk");
        lblMasuk.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblMasuk.setForeground(PUTIH);
        lblMasuk.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblKet = new JLabel("Bebas pakai username apa saja (password opsional)");
        lblKet.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblKet.setForeground(REDUP);
        lblKet.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField txtUser = buatInput("");
        JPasswordField txtPass = new JPasswordField("");
        txtPass.setBackground(BG_INPUT);
        txtPass.setForeground(PUTIH);
        txtPass.setCaretColor(CYAN);
        txtPass.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        txtPass.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtPass.setBorder(new CompoundBorder(
                new LineBorder(new Color(51, 75, 118)),
                new EmptyBorder(6, 10, 6, 10)
        ));

        JComboBox<String> cmbRole = new JComboBox<>(new String[]{"Peminjam", "Admin"});
        cmbRole.setBackground(BG_INPUT);
        cmbRole.setForeground(PUTIH);
        cmbRole.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        cmbRole.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnMasuk = new JButton("MASUK");
        btnMasuk.setBackground(CYAN);
        btnMasuk.setForeground(BG_GELAP);
        btnMasuk.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnMasuk.setFocusPainted(false);
        btnMasuk.setOpaque(true);
        btnMasuk.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btnMasuk.setAlignmentX(Component.LEFT_ALIGNMENT);

        Runnable prosesMasuk = () -> {
            String u = txtUser.getText().trim();
            String roleDipilih = String.valueOf(cmbRole.getSelectedItem());
            if (u.isEmpty()) {
                u = "Admin".equals(roleDipilih) ? "Admin Studio" : "Peminjam";
            }

            if ("Admin".equals(roleDipilih) || "admin".equalsIgnoreCase(u)) {
                new HalamanAdmin().setVisible(true);
            } else {
                new HalamanPeminjam(u).setVisible(true);
            }
            dispose();
        };

        btnMasuk.addActionListener(e -> prosesMasuk.run());
        txtUser.addActionListener(e -> prosesMasuk.run());
        txtPass.addActionListener(e -> prosesMasuk.run());
        getRootPane().setDefaultButton(btnMasuk);

        kanan.add(lblMasuk);
        kanan.add(Box.createVerticalStrut(4));
        kanan.add(lblKet);
        kanan.add(Box.createVerticalStrut(18));
        kanan.add(labelKecil("Username (Bebas)"));
        kanan.add(txtUser);
        kanan.add(Box.createVerticalStrut(12));
        kanan.add(labelKecil("Password (Opsional)"));
        kanan.add(txtPass);
        kanan.add(Box.createVerticalStrut(12));
        kanan.add(labelKecil("Masuk Sebagai"));
        kanan.add(cmbRole);
        kanan.add(Box.createVerticalStrut(20));
        kanan.add(btnMasuk);

        add(kiri);
        add(kanan);
    }

    private JPanel kotakStat(String angka, String ket) {
        JPanel p = new JPanel();
        p.setBackground(BG_KARTU);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(new CompoundBorder(
                new LineBorder(new Color(40, 58, 95)),
                new EmptyBorder(12, 14, 12, 14)
        ));
        JLabel a = new JLabel(angka);
        a.setFont(new Font("Segoe UI", Font.BOLD, 22));
        a.setForeground(CYAN);
        JLabel k = new JLabel(ket);
        k.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        k.setForeground(REDUP);
        p.add(a);
        p.add(k);
        return p;
    }

    private JLabel labelKecil(String t) {
        JLabel l = new JLabel(t);
        l.setForeground(REDUP);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private JTextField buatInput(String isi) {
        JTextField f = new JTextField(isi);
        f.setBackground(BG_INPUT);
        f.setForeground(PUTIH);
        f.setCaretColor(CYAN);
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        f.setAlignmentX(Component.LEFT_ALIGNMENT);
        f.setBorder(new CompoundBorder(
                new LineBorder(new Color(51, 75, 118)),
                new EmptyBorder(6, 10, 6, 10)
        ));
        return f;
    }
}
