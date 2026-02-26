package cabinetMedical.service;

import cabinetMedical.dao.PatientDAO;
import cabinetMedical.model.Patient;
import java.util.List;
import java.util.Optional;

public class PatientService {
    private PatientDAO patientDAO;

    public PatientService(PatientDAO patientDAO) {
        this.patientDAO = patientDAO;
    }

    public Patient createPatient(Patient patient) {
        return patientDAO.save(patient);
    }

    public Patient updatePatient(Patient patient) {
        return patientDAO.save(patient);
    }

    public boolean deletePatient(Long id) {
        if (patientDAO.findById(id).isPresent()) {
            patientDAO.delete(id);
            return true;
        }
        return false;
    }

    public Optional<Patient> findPatientById(Long id) {
        return patientDAO.findById(id);
    }

    public List<Patient> findAllPatients() {
        return patientDAO.findAll();
    }

    public List<Patient> searchPatients(String keyword) {
        return patientDAO.search(keyword);
    }

    public List<Patient> findPatientsByNom(String nom) {
        return patientDAO.findByNom(nom);
    }

    public List<Patient> findPatientsByPrenom(String prenom) {
        return patientDAO.findByPrenom(prenom);
    }

    public List<Patient> findPatientsByTelephone(String telephone) {
        return patientDAO.findByTelephone(telephone);
    }

    public boolean isPatientExists(Long id) {
        return patientDAO.findById(id).isPresent();
    }

    public long getTotalPatientsCount() {
        return patientDAO.findAll().size();
    }
}
