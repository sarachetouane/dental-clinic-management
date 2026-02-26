package cabinetMedical;

import cabinetMedical.ui.MainFrame;
import javax.swing.SwingUtilities;

/**
 * Main application class for Cabinet Medical Management System
 */
public class MainApplication {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Set Look and Feel
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
                
                // Create and show main frame
                MainFrame mainFrame = new MainFrame();
                mainFrame.setVisible(true);
                
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, 
                    "Erreur lors du démarrage de l'application: " + e.getMessage(), 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
