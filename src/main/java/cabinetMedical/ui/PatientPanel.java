package cabinetMedical.ui;

import cabinetMedical.model.Patient;
import cabinetMedical.service.PatientService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class PatientPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private PatientService patientService;
    private JTable patientTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    public PatientPanel() {
        this.patientService = new PatientService(new cabinetMedical.dao.PatientDAO());
        initComponents();
        loadPatients();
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

        JLabel titleLabel = new JLabel("Gestion des Patients");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(70, 130, 180));
        headerPanel.add(titleLabel, BorderLayout.WEST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton addButton = new JButton("➕ Ajouter");
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.addActionListener(e -> showAddPatientDialog());
        
        JButton editButton = new JButton("✏️ Modifier");
        editButton.setBackground(new Color(52, 152, 219));
        editButton.setForeground(Color.WHITE);
        editButton.setFocusPainted(false);
        editButton.addActionListener(e -> showEditPatientDialog());
        
        JButton deleteButton = new JButton("🗑️ Supprimer");
        deleteButton.setBackground(new Color(231, 76, 60));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.addActionListener(e -> deletePatient());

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
        searchButton.addActionListener(e -> searchPatients());
        
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        
        return searchPanel;
    }

    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);

        String[] columns = {"ID", "Nom", "Prénom", "Téléphone", "Email", "Date de Naissance"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        patientTable = new JTable(tableModel);
        patientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        patientTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        patientTable.setFont(new Font("Arial", Font.PLAIN, 12));
        patientTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(patientTable);
        scrollPane.setPreferredSize(new Dimension(0, 400));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        return tablePanel;
    }

    private void loadPatients() {
        tableModel.setRowCount(0);
        List<Patient> patients = patientService.findAllPatients();
        
        for (Patient patient : patients) {
            Object[] row = {
                patient.getId(),
                patient.getNom(),
                patient.getPrenom(),
                patient.getTelephone(),
                patient.getEmail(),
                patient.getDateNaissance()
            };
            tableModel.addRow(row);
        }
    }

    private void searchPatients() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadPatients();
        } else {
            tableModel.setRowCount(0);
            List<Patient> patients = patientService.searchPatients(keyword);
            
            for (Patient patient : patients) {
                Object[] row = {
                    patient.getId(),
                    patient.getNom(),
                    patient.getPrenom(),
                    patient.getTelephone(),
                    patient.getEmail(),
                    patient.getDateNaissance()
                };
                tableModel.addRow(row);
            }
        }
    }

    private void showAddPatientDialog() {
        PatientDialog dialog = new PatientDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Ajouter un patient", null);
        dialog.setVisible(true);
        
        if (dialog.isConfirmed()) {
            Patient patient = dialog.getPatient();
            patientService.createPatient(patient);
            loadPatients();
            JOptionPane.showMessageDialog(this, "Patient ajouté avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void showEditPatientDialog() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un patient à modifier", "Avertissement", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Long patientId = (Long) tableModel.getValueAt(selectedRow, 0);
        Patient patient = patientService.findPatientById(patientId).orElse(null);
        
        if (patient != null) {
            PatientDialog dialog = new PatientDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Modifier un patient", patient);
            dialog.setVisible(true);
            
            if (dialog.isConfirmed()) {
                Patient updatedPatient = dialog.getPatient();
                patientService.updatePatient(updatedPatient);
                loadPatients();
                JOptionPane.showMessageDialog(this, "Patient modifié avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void deletePatient() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un patient à supprimer", "Avertissement", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Êtes-vous sûr de vouloir supprimer ce patient ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            Long patientId = (Long) tableModel.getValueAt(selectedRow, 0);
            patientService.deletePatient(patientId);
            loadPatients();
            JOptionPane.showMessageDialog(this, "Patient supprimé avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
