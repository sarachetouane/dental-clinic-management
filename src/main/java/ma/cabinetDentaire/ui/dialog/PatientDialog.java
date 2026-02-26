package ma.cabinetDentaire.ui.dialog;

import ma.cabinetDentaire.mvc.model.Patient;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PatientDialog extends JDialog {
    private static final long serialVersionUID = 1L;
    
    private JTextField nomField, prenomField, telephoneField, emailField, adresseField;
    private JTextField numeroSecuriteSocialeField, medecinTraitantField;
    private JTextArea allergieArea, antecedentsArea;
    private JFormattedTextField dateNaissanceField;
    private JButton okButton, cancelButton;
    private boolean confirmed = false;
    private Patient patient;

    public PatientDialog(JFrame parent, String title, Patient patient) {
        super(parent, title, true);
        this.patient = patient;
        initComponents();
        setupData();
        setLocationRelativeTo(parent);
    }

    private void initComponents() {
        setSize(500, 600);
        setLayout(new BorderLayout());
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Nom
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(new JLabel("Nom:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        nomField = new JTextField(20);
        mainPanel.add(nomField, gbc);

        // Prénom
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        mainPanel.add(new JLabel("Prénom:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        prenomField = new JTextField(20);
        mainPanel.add(prenomField, gbc);

        // Date de naissance
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        mainPanel.add(new JLabel("Date de naissance (dd/MM/yyyy):"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            dateNaissanceField = new JFormattedTextField(formatter);
            dateNaissanceField.setColumns(20);
        } catch (Exception e) {
            dateNaissanceField = new JTextField(20);
        }
        mainPanel.add(dateNaissanceField, gbc);

        // Téléphone
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        mainPanel.add(new JLabel("Téléphone:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        telephoneField = new JTextField(20);
        mainPanel.add(telephoneField, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0;
        mainPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        emailField = new JTextField(20);
        mainPanel.add(emailField, gbc);

        // Adresse
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0;
        mainPanel.add(new JLabel("Adresse:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        adresseField = new JTextField(20);
        mainPanel.add(adresseField, gbc);

        // Numéro sécurité sociale
        gbc.gridx = 0; gbc.gridy = 6; gbc.weightx = 0;
        mainPanel.add(new JLabel("N° Sécurité Sociale:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        numeroSecuriteSocialeField = new JTextField(20);
        mainPanel.add(numeroSecuriteSocialeField, gbc);

        // Médecin traitant
        gbc.gridx = 0; gbc.gridy = 7; gbc.weightx = 0;
        mainPanel.add(new JLabel("Médecin traitant:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        medecinTraitantField = new JTextField(20);
        mainPanel.add(medecinTraitantField, gbc);

        // Allergies
        gbc.gridx = 0; gbc.gridy = 8; gbc.weightx = 0;
        mainPanel.add(new JLabel("Allergies:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.BOTH;
        allergieArea = new JTextArea(3, 20);
        allergieArea.setLineWrap(true);
        allergieArea.setWrapStyleWord(true);
        JScrollPane allergieScroll = new JScrollPane(allergieArea);
        mainPanel.add(allergieScroll, gbc);

        // Antécédents
        gbc.gridx = 0; gbc.gridy = 9; gbc.weightx = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(new JLabel("Antécédents:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.BOTH;
        antecedentsArea = new JTextArea(3, 20);
        antecedentsArea.setLineWrap(true);
        antecedentsArea.setWrapStyleWord(true);
        JScrollPane antecedentsScroll = new JScrollPane(antecedentsArea);
        mainPanel.add(antecedentsScroll, gbc);

        add(mainPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        okButton = new JButton("OK");
        cancelButton = new JButton("Annuler");
        
        okButton.addActionListener(e -> {
            if (validateInput()) {
                confirmed = true;
                dispose();
            }
        });
        
        cancelButton.addActionListener(e -> {
            confirmed = false;
            dispose();
        });
        
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void setupData() {
        if (patient != null) {
            nomField.setText(patient.getNom());
            prenomField.setText(patient.getPrenom());
            telephoneField.setText(patient.getTelephone());
            emailField.setText(patient.getEmail());
            adresseField.setText(patient.getAdresse());
            numeroSecuriteSocialeField.setText(patient.getNumeroSecuriteSociale());
            medecinTraitantField.setText(patient.getMedecinTraitant());
            allergieArea.setText(patient.getAllergie());
            antecedentsArea.setText(patient.getAntecedents());
            
            if (patient.getDateNaissance() != null) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                dateNaissanceField.setText(patient.getDateNaissance().format(formatter));
            }
        }
    }

    private boolean validateInput() {
        if (nomField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le nom est obligatoire", "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (prenomField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le prénom est obligatoire", "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (telephoneField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Le téléphone est obligatoire", "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    public Patient getPatient() {
        Patient p = new Patient();
        if (patient != null) {
            p.setId(patient.getId());
        }
        
        p.setNom(nomField.getText().trim());
        p.setPrenom(prenomField.getText().trim());
        p.setTelephone(telephoneField.getText().trim());
        p.setEmail(emailField.getText().trim());
        p.setAdresse(adresseField.getText().trim());
        p.setNumeroSecuriteSociale(numeroSecuriteSocialeField.getText().trim());
        p.setMedecinTraitant(medecinTraitantField.getText().trim());
        p.setAllergie(allergieArea.getText().trim());
        p.setAntecedents(antecedentsArea.getText().trim());
        
        // Parse date
        try {
            String dateStr = dateNaissanceField.getText().trim();
            if (!dateStr.isEmpty()) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                p.setDateNaissance(LocalDate.parse(dateStr, formatter));
            }
        } catch (Exception e) {
            // Invalid date, keep null
        }
        
        return p;
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}
