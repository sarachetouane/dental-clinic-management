package cabinetMedical.ui;

import cabinetMedical.model.RendezVous;
import cabinetMedical.model.Patient;
import cabinetMedical.model.Medecin;
import cabinetMedical.service.RendezVousService;
import cabinetMedical.service.PatientService;
import cabinetMedical.service.MedecinService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class RendezVousPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private RendezVousService rendezVousService;
    private PatientService patientService;
    private MedecinService medecinService;
    private JTable rendezVousTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    public RendezVousPanel() {
        this.rendezVousService = new RendezVousService(new cabinetMedical.dao.RendezVousDAO());
        this.patientService = new PatientService(new cabinetMedical.dao.PatientDAO());
        this.medecinService = new MedecinService(new cabinetMedical.dao.MedecinDAO());
        initComponents();
        loadRendezVous();
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header panel
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Search panel
        JPanel searchPanel = createSearchPanel();
        add(searchPanel, BorderLayout.CENTER);

        // Table panel
        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("Gestion des Rendez-vous");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(70, 130, 180));
        headerPanel.add(titleLabel, BorderLayout.WEST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton addButton = new JButton("➕ Ajouter");
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.addActionListener(e -> showAddRendezVousDialog());
        
        JButton editButton = new JButton("✏️ Modifier");
        editButton.setBackground(new Color(52, 152, 219));
        editButton.setForeground(Color.WHITE);
        editButton.setFocusPainted(false);
        editButton.addActionListener(e -> showEditRendezVousDialog());
        
        JButton deleteButton = new JButton("🗑️ Supprimer");
        deleteButton.setBackground(new Color(231, 76, 60));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.addActionListener(e -> deleteRendezVous());

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        headerPanel.add(buttonPanel, BorderLayout.EAST);

        return headerPanel;
    }

    private JPanel createSearchPanel() {
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(Color.WHITE);
        
        JLabel searchLabel = new JLabel("Rechercher:");
        searchField = new JTextField(20);
        JButton searchButton = new JButton("🔍 Rechercher");
        searchButton.addActionListener(e -> searchRendezVous());
        
        JButton todayButton = new JButton("📅 Aujourd'hui");
        todayButton.addActionListener(e -> showTodayRendezVous());
        
        JButton upcomingButton = new JButton("⏰ À venir");
        upcomingButton.addActionListener(e -> showUpcomingRendezVous());
        
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(todayButton);
        searchPanel.add(upcomingButton);
        
        return searchPanel;
    }

    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);

        String[] columns = {"ID", "Patient", "Médecin", "Date", "Heure", "Motif", "Statut"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        rendezVousTable = new JTable(tableModel);
        rendezVousTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        rendezVousTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        rendezVousTable.setFont(new Font("Arial", Font.PLAIN, 12));
        rendezVousTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(rendezVousTable);
        scrollPane.setPreferredSize(new Dimension(0, 400));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        return tablePanel;
    }

    private void loadRendezVous() {
        tableModel.setRowCount(0);
        List<RendezVous> rendezVousList = rendezVousService.findAllRendezVous();
        
        for (RendezVous rdv : rendezVousList) {
            Object[] row = {
                rdv.getId(),
                rdv.getPatient().getNom() + " " + rdv.getPatient().getPrenom(),
                "Dr. " + rdv.getMedecin().getPrenom() + " " + rdv.getMedecin().getNom(),
                rdv.getDateHeure().toLocalDate(),
                rdv.getDateHeure().toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm")),
                rdv.getMotif(),
                rdv.getStatut()
            };
            tableModel.addRow(row);
        }
    }

    private void searchRendezVous() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadRendezVous();
        } else {
            tableModel.setRowCount(0);
            List<RendezVous> allRendezVous = rendezVousService.findAllRendezVous();
            
            for (RendezVous rdv : allRendezVous) {
                if (rdv.getMotif().toLowerCase().contains(keyword.toLowerCase()) ||
                    rdv.getPatient().getNom().toLowerCase().contains(keyword.toLowerCase()) ||
                    rdv.getPatient().getPrenom().toLowerCase().contains(keyword.toLowerCase()) ||
                    rdv.getMedecin().getNom().toLowerCase().contains(keyword.toLowerCase()) ||
                    rdv.getMedecin().getPrenom().toLowerCase().contains(keyword.toLowerCase())) {
                    
                    Object[] row = {
                        rdv.getId(),
                        rdv.getPatient().getNom() + " " + rdv.getPatient().getPrenom(),
                        "Dr. " + rdv.getMedecin().getPrenom() + " " + rdv.getMedecin().getNom(),
                        rdv.getDateHeure().toLocalDate(),
                        rdv.getDateHeure().toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm")),
                        rdv.getMotif(),
                        rdv.getStatut()
                    };
                    tableModel.addRow(row);
                }
            }
        }
    }

    private void showTodayRendezVous() {
        tableModel.setRowCount(0);
        List<RendezVous> todayRdv = rendezVousService.findTodayRendezVous();
        
        for (RendezVous rdv : todayRdv) {
            Object[] row = {
                rdv.getId(),
                rdv.getPatient().getNom() + " " + rdv.getPatient().getPrenom(),
                "Dr. " + rdv.getMedecin().getPrenom() + " " + rdv.getMedecin().getNom(),
                rdv.getDateHeure().toLocalDate(),
                rdv.getDateHeure().toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm")),
                rdv.getMotif(),
                rdv.getStatut()
            };
            tableModel.addRow(row);
        }
    }

    private void showUpcomingRendezVous() {
        tableModel.setRowCount(0);
        List<RendezVous> upcomingRdv = rendezVousService.findUpcomingRendezVous();
        
        for (RendezVous rdv : upcomingRdv) {
            Object[] row = {
                rdv.getId(),
                rdv.getPatient().getNom() + " " + rdv.getPatient().getPrenom(),
                "Dr. " + rdv.getMedecin().getPrenom() + " " + rdv.getMedecin().getNom(),
                rdv.getDateHeure().toLocalDate(),
                rdv.getDateHeure().toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm")),
                rdv.getMotif(),
                rdv.getStatut()
            };
            tableModel.addRow(row);
        }
    }

    private void showAddRendezVousDialog() {
        RendezVousDialog dialog = new RendezVousDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Ajouter un rendez-vous", null, patientService, medecinService);
        dialog.setVisible(true);
        
        if (dialog.isConfirmed()) {
            RendezVous rendezVous = dialog.getRendezVous();
            rendezVousService.createRendezVous(rendezVous);
            loadRendezVous();
            JOptionPane.showMessageDialog(this, "Rendez-vous ajouté avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void showEditRendezVousDialog() {
        int selectedRow = rendezVousTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un rendez-vous à modifier", "Avertissement", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Long rdvId = (Long) tableModel.getValueAt(selectedRow, 0);
        RendezVous rendezVous = rendezVousService.findRendezVousById(rdvId).orElse(null);
        
        if (rendezVous != null) {
            RendezVousDialog dialog = new RendezVousDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Modifier un rendez-vous", rendezVous, patientService, medecinService);
            dialog.setVisible(true);
            
            if (dialog.isConfirmed()) {
                RendezVous updatedRdv = dialog.getRendezVous();
                rendezVousService.updateRendezVous(updatedRdv);
                loadRendezVous();
                JOptionPane.showMessageDialog(this, "Rendez-vous modifié avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void deleteRendezVous() {
        int selectedRow = rendezVousTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un rendez-vous à supprimer", "Avertissement", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Êtes-vous sûr de vouloir supprimer ce rendez-vous ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            Long rdvId = (Long) tableModel.getValueAt(selectedRow, 0);
            rendezVousService.deleteRendezVous(rdvId);
            loadRendezVous();
            JOptionPane.showMessageDialog(this, "Rendez-vous supprimé avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
