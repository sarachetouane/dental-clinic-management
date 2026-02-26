package ma.cabinetDentaire.mvc.controller;

import ma.cabinetDentaire.mvc.model.Patient;
import ma.cabinetDentaire.mvc.view.PatientView;
import ma.cabinetDentaire.service.PatientService;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class PatientController {
    private PatientService patientService;
    private PatientView patientView;

    public PatientController(PatientService patientService, PatientView patientView) {
        this.patientService = patientService;
        this.patientView = patientView;
        initController();
    }

    private void initController() {
        patientView.getAddButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAddPatientDialog();
            }
        });

        patientView.getEditButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showEditPatientDialog();
            }
        });

        patientView.getDeleteButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deletePatient();
            }
        });

        patientView.getSearchButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchPatients();
            }
        });

        loadPatients();
    }

    public Patient createPatient(Patient patient) {
        return patientService.savePatient(patient);
    }

    public Patient updatePatient(Patient patient) {
        return patientService.updatePatient(patient);
    }

    public void deletePatient(Long id) {
        patientService.deletePatient(id);
    }

    public Patient findPatientById(Long id) {
        return patientService.findPatientById(id);
    }

    public List<Patient> findAllPatients() {
        return patientService.findAllPatients();
    }

    public List<Patient> searchPatients(String keyword) {
        return patientService.searchPatients(keyword);
    }

    private void loadPatients() {
        List<Patient> patients = findAllPatients();
        patientView.updatePatientTable(patients);
    }

    private void searchPatients() {
        String keyword = patientView.getSearchText();
        if (keyword.isEmpty()) {
            loadPatients();
        } else {
            List<Patient> patients = searchPatients(keyword);
            patientView.updatePatientTable(patients);
        }
    }

    private void showAddPatientDialog() {
        PatientDialog dialog = new PatientDialog((JFrame) SwingUtilities.getWindowAncestor(patientView), "Ajouter un patient", null);
        dialog.setVisible(true);
        
        if (dialog.isConfirmed()) {
            Patient patient = dialog.getPatient();
            createPatient(patient);
            loadPatients();
            patientView.showMessage("Patient ajouté avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void showEditPatientDialog() {
        Patient selectedPatient = patientView.getSelectedPatient();
        if (selectedPatient == null) {
            patientView.showMessage("Veuillez sélectionner un patient à modifier", "Avertissement", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Patient patient = findPatientById(selectedPatient.getId());
        if (patient != null) {
            PatientDialog dialog = new PatientDialog((JFrame) SwingUtilities.getWindowAncestor(patientView), "Modifier un patient", patient);
            dialog.setVisible(true);
            
            if (dialog.isConfirmed()) {
                Patient updatedPatient = dialog.getPatient();
                updatePatient(updatedPatient);
                loadPatients();
                patientView.showMessage("Patient modifié avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    private void deletePatient() {
        Patient selectedPatient = patientView.getSelectedPatient();
        if (selectedPatient == null) {
            patientView.showMessage("Veuillez sélectionner un patient à supprimer", "Avertissement", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = patientView.showConfirmDialog("Êtes-vous sûr de vouloir supprimer ce patient ?");
        if (confirm == JOptionPane.YES_OPTION) {
            deletePatient(selectedPatient.getId());
            loadPatients();
            patientView.showMessage("Patient supprimé avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
