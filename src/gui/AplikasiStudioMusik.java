package gui;

import javax.swing.SwingUtilities;

public class AplikasiStudioMusik {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JendelaUtamaMusik().setVisible(true));
    }
}