package ma.cabinetDentaire.service.impl;

import ma.cabinetDentaire.mvc.model.Patient;
import ma.cabinetDentaire.service.PatientService;
import ma.cabinetDentaire.dao.PatientDAO;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PatientServiceImpl implements PatientService {
    private PatientDAO patientDAO;

    public PatientServiceImpl(PatientDAO patientDAO) {
        this.patientDAO = patientDAO;
    }

    @Override
    public Patient savePatient(Patient patient) {
        return patientDAO.save(patient);
    }

    @Override
    public Patient updatePatient(Patient patient) {
        return patientDAO.save(patient);
    }

    @Override
    public void deletePatient(Long id) {
        patientDAO.delete(id);
    }

    @Override
    public Patient findPatientById(Long id) {
        Optional<Patient> patient = patientDAO.findById(id);
        return patient.orElse(null);
    }

    @Override
    public List<Patient> findAllPatients() {
        return patientDAO.findAll();
    }

    @Override
    public List<Patient> searchPatients(String keyword) {
        return patientDAO.search(keyword);
    }

    @Override
    public List<Patient> findPatientsByNom(String nom) {
        return patientDAO.findByNom(nom);
    }

    @Override
    public List<Patient> findPatientsByPrenom(String prenom) {
        return patientDAO.findByPrenom(prenom);
    }

    @Override
    public List<Patient> findPatientsByTelephone(String telephone) {
        return patientDAO.findByTelephone(telephone);
    }

    @Override
    public boolean isPatientExists(Long id) {
        return patientDAO.findById(id).isPresent();
    }

    @Override
    public long getTotalPatientsCount() {
        return patientDAO.findAll().size();
    }
}
