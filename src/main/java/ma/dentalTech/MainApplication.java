package ma.dentalTech;

import ma.dentalTech.ui.SwingDashboard;
import javax.swing.SwingUtilities;

/**
 * Main application class for Dental Clinic Management System
 */
public class MainApplication {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new SwingDashboard().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
