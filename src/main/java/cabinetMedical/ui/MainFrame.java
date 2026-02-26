package cabinetMedical.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {
    private static final long serialVersionUID = 1L;
    
    private PatientPanel patientPanel;
    private MedecinPanel medecinPanel;
    private RendezVousPanel rendezVousPanel;
    private JPanel currentPanel;

    public MainFrame() {
        setTitle("Cabinet Médical - Système de Gestion");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initComponents();
    }

    private void initComponents() {
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Header
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Menu panel
        JPanel menuPanel = createMenuPanel();
        mainPanel.add(menuPanel, BorderLayout.WEST);
        
        // Content panel
        currentPanel = new JPanel();
        currentPanel.setBackground(Color.WHITE);
        mainPanel.add(currentPanel, BorderLayout.CENTER);
        
        add(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.setPreferredSize(new Dimension(0, 80));

        JLabel titleLabel = new JLabel("CABINET MÉDICAL - SYSTÈME DE GESTION", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.CENTER);

        JLabel dateLabel = new JLabel(java.time.LocalDate.now().toString(), SwingConstants.CENTER);
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        dateLabel.setForeground(Color.WHITE);
        headerPanel.add(dateLabel, BorderLayout.EAST);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));

        return headerPanel;
    }

    private JPanel createMenuPanel() {
        JPanel menuPanel = new JPanel(new GridLayout(0, 1, 0, 10));
        menuPanel.setBackground(new Color(240, 248, 255));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        menuPanel.setPreferredSize(new Dimension(250, 0));

        String[] menuItems = {
            "📋 Tableau de bord",
            "👥 Gestion des Patients",
            "👨‍⚕️ Gestion des Médecins",
            "📅 Rendez-vous",
            "📊 Statistiques",
            "⚙️ Paramètres",
            "🚪 Quitter"
        };

        for (String item : menuItems) {
            JButton button = createMenuButton(item);
            menuPanel.add(button);
        }

        return menuPanel;
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setBackground(Color.WHITE);
        button.setForeground(new Color(70, 130, 180));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 1));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleMenuAction(text);
            }
        });

        return button;
    }

    private void handleMenuAction(String action) {
        switch (action) {
            case "📋 Tableau de bord":
                showDashboard();
                break;
            case "👥 Gestion des Patients":
                showPatientManagement();
                break;
            case "👨‍⚕️ Gestion des Médecins":
                showMedecinManagement();
                break;
            case "📅 Rendez-vous":
                showRendezVousManagement();
                break;
            case "📊 Statistiques":
                JOptionPane.showMessageDialog(this, "Module Statistiques - En cours de développement", "Information", JOptionPane.INFORMATION_MESSAGE);
                break;
            case "⚙️ Paramètres":
                JOptionPane.showMessageDialog(this, "Module Paramètres - En cours de développement", "Information", JOptionPane.INFORMATION_MESSAGE);
                break;
            case "🚪 Quitter":
                int confirm = JOptionPane.showConfirmDialog(this, "Voulez-vous vraiment quitter l'application ?", "Confirmation", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
                break;
        }
    }

    private void showDashboard() {
        JPanel dashboardPanel = new JPanel(new BorderLayout());
        dashboardPanel.setBackground(Color.WHITE);
        
        JLabel welcomeLabel = new JLabel("TABLEAU DE BORD", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 32));
        welcomeLabel.setForeground(new Color(70, 130, 180));
        dashboardPanel.add(welcomeLabel, BorderLayout.CENTER);
        
        switchPanel(dashboardPanel);
    }

    private void showPatientManagement() {
        if (patientPanel == null) {
            patientPanel = new PatientPanel();
        }
        switchPanel(patientPanel);
    }

    private void showMedecinManagement() {
        if (medecinPanel == null) {
            medecinPanel = new MedecinPanel();
        }
        switchPanel(medecinPanel);
    }

    private void showRendezVousManagement() {
        if (rendezVousPanel == null) {
            rendezVousPanel = new RendezVousPanel();
        }
        switchPanel(rendezVousPanel);
    }

    private void switchPanel(JPanel newPanel) {
        getContentPane().remove(currentPanel);
        currentPanel = newPanel;
        getContentPane().add(currentPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }
}
