import javax.swing.SwingUtilities;

public class MainSIMUSIK {
    public static void main(String[] args) {
        DataStudio.muatAwal();
        SwingUtilities.invokeLater(() -> new HalamanLogin().setVisible(true));
    }
}