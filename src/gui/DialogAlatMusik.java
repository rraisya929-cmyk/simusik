package gui;

import java.awt.Frame;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import model.AlatMusik;
import model.DrumSet;
import model.Gitar;
import model.Keyboard;

public class DialogAlatMusik extends JDialog {

    private AlatMusik hasilAlat;
    private final JComboBox<String> cmbJenis = new JComboBox<>(new String[]{"Gitar", "Keyboard", "DrumSet"});
    private final JTextField txtKode = new JTextField(15);
    private final JTextField txtNama = new JTextField(15);
    private final JTextField txtTahun = new JTextField("2024", 15);
    private final JTextField txtDetail = new JTextField("Elektrik", 15);

    public DialogAlatMusik(Frame owner) {
        super(owner, "Tambah Alat Musik Studio", true);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 8, 8));
        panel.add(new JLabel("Jenis Alat:"));
        panel.add(cmbJenis);
        panel.add(new JLabel("Kode Alat:"));
        panel.add(txtKode);
        panel.add(new JLabel("Nama Alat:"));
        panel.add(txtNama);
        panel.add(new JLabel("Tahun Perolehan:"));
        panel.add(txtTahun);
        panel.add(new JLabel("Tipe / Tuts / Stick:"));
        panel.add(txtDetail);

        cmbJenis.addActionListener(e -> {
            String jenis = (String) cmbJenis.getSelectedItem();
            if ("Gitar".equals(jenis)) {
                txtDetail.setText("Elektrik");
            } else if ("Keyboard".equals(jenis)) {
                txtDetail.setText("88");
            } else {
                txtDetail.setText("5");
            }
        });

        JButton btnSimpan = new JButton("Simpan");
        JButton btnBatal = new JButton("Batal");

        btnSimpan.addActionListener(e -> simpan());
        btnBatal.addActionListener(e -> dispose());

        JPanel bawah = new JPanel();
        bawah.add(btnSimpan);
        bawah.add(btnBatal);

        setLayout(new java.awt.BorderLayout(10, 10));
        add(panel, java.awt.BorderLayout.CENTER);
        add(bawah, java.awt.BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(getOwner());
    }

    private void simpan() {
        try {
            String kode = txtKode.getText().trim();
            String nama = txtNama.getText().trim();
            int tahun = Integer.parseInt(txtTahun.getText().trim());
            String jenis = (String) cmbJenis.getSelectedItem();

            if ("Gitar".equals(jenis)) {
                hasilAlat = new Gitar(kode, nama, tahun, txtDetail.getText().trim(), true);
            } else if ("Keyboard".equals(jenis)) {
                int tuts = Integer.parseInt(txtDetail.getText().trim());
                hasilAlat = new Keyboard(kode, nama, tahun, tuts, 15);
            } else {
                int stick = Integer.parseInt(txtDetail.getText().trim());
                hasilAlat = new DrumSet(kode, nama, tahun, 5, stick, 2);
            }
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Tahun atau angka detail harus berupa bilangan bulat.",
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
        }
    }

    public AlatMusik getHasilAlat() {
        return hasilAlat;
    }
}