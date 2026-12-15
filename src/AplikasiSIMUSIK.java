import gui.JendelaUtamaMusik;
import javax.swing.SwingUtilities;

public class AplikasiSIMUSIK {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JendelaUtamaMusik().setVisible(true));
    }
}