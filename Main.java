import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HostelManager manager = new HostelManager();
            new HostelApp(manager).setVisible(true);
        });
    }
}

