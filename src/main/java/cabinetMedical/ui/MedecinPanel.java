package cabinetMedical.ui;

import cabinetMedical.model.Medecin;
import cabinetMedical.service.MedecinService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class MedecinPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private MedecinService medecinService;
    private JTable medecinTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    public MedecinPanel() {
        this.medecinService = new MedecinService(new cabinetMedical.dao.MedecinDAO());
        initComponents();
        loadMedecins();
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

        JLabel titleLabel = new JLabel("Gestion des Médecins");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(70, 130, 180));
        headerPanel.add(titleLabel, BorderLayout.WEST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        JButton addButton = new JButton("➕ Ajouter");
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.addActionListener(e -> showAddMedecinDialog());
        
        JButton editButton = new JButton("✏️ Modifier");
        editButton.setBackground(new Color(52, 152, 219));
        editButton.setForeground(Color.WHITE);
        editButton.setFocusPainted(false);
        editButton.addActionListener(e -> showEditMedecinDialog());
        
        JButton deleteButton = new JButton("🗑️ Supprimer");
        deleteButton.setBackground(new Color(231, 76, 60));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.addActionListener(e -> deleteMedecin());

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
        searchButton.addActionListener(e -> searchMedecins());
        
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        
        return searchPanel;
    }

    private JPanel createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);

        String[] columns = {"ID", "Nom", "Prénom", "Spécialité", "Téléphone", "Email", "RPPS"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        medecinTable = new JTable(tableModel);
        medecinTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        medecinTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        medecinTable.setFont(new Font("Arial", Font.PLAIN, 12));
        medecinTable.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(medecinTable);
        scrollPane.setPreferredSize(new Dimension(0, 400));
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        return tablePanel;
    }

    private void loadMedecins() {
        tableModel.setRowCount(0);
        List<Medecin> medecins = medecinService.findAllMedecins();
        
        for (Medecin medecin : medecins) {
            Object[] row = {
                medecin.getId(),
                medecin.getNom(),
                medecin.getPrenom(),
                medecin.getSpecialite(),
                medecin.getTelephone(),
                medecin.getEmail(),
                medecin.getNumeroRpps()
            };
            tableModel.addRow(row);
        }
    }

    private void searchMedecins() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            loadMedecins();
        } else {
            tableModel.setRowCount(0);
            List<Medecin> medecins = medecinService.searchMedecins(keyword);
            
            for (Medecin medecin : medecins) {
                Object[] row = {
                    medecin.getId(),
                    medecin.getNom(),
                    medecin.getPrenom(),
                    medecin.getSpecialite(),
                    medecin.getTelephone(),
                    medecin.getEmail(),
                    medecin.getNumeroRpps()
                };
                tableModel.addRow(row);
            }
        }
    }

    private void showAddMedecinDialog() {
        MedecinDialog dialog = new MedecinDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Ajouter un médecin", null);
        dialog.setVisible(true);
        
        if (dialog.isConfirmed()) {
            Medecin medecin = dialog.getMedecin();
            medecinService.createMedecin(medecin);
            loadMedecins();
            JOptionPane.showMessageDialog(this, "Médecin ajouté avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void showEditMedecinDialog() {
        int selectedRow = medecinTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un médecin à modifier", "Avertissement", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Long medecinId = (Long) tableModel.getValueAt(selectedRow, 0);
        Medecin medecin = medecinService.findMedecinById(medecinId).orElse(null);
        
        if (medecin != null) {
            MedecinDialog dialog = new MedecinDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Modifier un médecin", medecin);
            dialog.setVisible(true);
            
            if (dialog.isConfirmed()) {
                Medecin updatedMedecin = dialog.getMedecin();
                medecinService.updateMedecin(updatedMedecin);
                loadMedecins();
                JOptionPane.showMessageDialog(this, "Médecin modifié avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void deleteMedecin() {
        int selectedRow = medecinTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un médecin à supprimer", "Avertissement", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Êtes-vous sûr de vouloir supprimer ce médecin ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            Long medecinId = (Long) tableModel.getValueAt(selectedRow, 0);
            medecinService.deleteMedecin(medecinId);
            loadMedecins();
            JOptionPane.showMessageDialog(this, "Médecin supprimé avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
