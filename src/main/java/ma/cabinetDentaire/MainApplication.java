package ma.cabinetDentaire;

import ma.cabinetDentaire.mvc.view.PatientView;
import ma.cabinetDentaire.mvc.controller.PatientController;
import ma.cabinetDentaire.service.impl.PatientServiceImpl;
import ma.cabinetDentaire.dao.PatientDAO;
import javax.swing.*;
import javax.swing.SwingUtilities;

/**
 * Main application class for Cabinet Dentaire Management System
 * Using MVC architecture pattern
 */
public class MainApplication {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Set Look and Feel
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
                
                // Create MVC components for Patient management
                PatientDAO patientDAO = new PatientDAO();
                PatientServiceImpl patientService = new PatientServiceImpl(patientDAO);
                PatientView patientView = new PatientView();
                PatientController patientController = new PatientController(patientService, patientView);
                
                // Create main frame
                JFrame mainFrame = new JFrame("Cabinet Dentaire - Système de Gestion");
                mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                mainFrame.setSize(1200, 800);
                mainFrame.setLocationRelativeTo(null);
                
                // Add patient view to main frame
                mainFrame.add(patientView);
                
                // Create menu bar
                JMenuBar menuBar = createMenuBar();
                mainFrame.setJMenuBar(menuBar);
                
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
    
    private static JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // File menu
        JMenu fileMenu = new JMenu("Fichier");
        JMenuItem exitItem = new JMenuItem("Quitter");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        
        // Patients menu
        JMenu patientsMenu = new JMenu("Patients");
        JMenuItem managePatientsItem = new JMenuItem("Gérer les patients");
        patientsMenu.add(managePatientsItem);
        menuBar.add(patientsMenu);
        
        // Help menu
        JMenu helpMenu = new JMenu("Aide");
        JMenuItem aboutItem = new JMenuItem("À propos");
        aboutItem.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, 
                "Cabinet Dentaire Management System\nVersion 1.0\nArchitecture MVC", 
                "À propos", 
                JOptionPane.INFORMATION_MESSAGE);
        });
        helpMenu.add(aboutItem);
        menuBar.add(helpMenu);
        
        return menuBar;
    }
}
