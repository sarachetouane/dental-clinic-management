package ma.cabinetDentaire.service;

import ma.dentalTech.entities.users.Patient;
import java.util.List;

public interface PatientService {
    Patient savePatient(Patient patient);
    Patient updatePatient(Patient patient);
    void deletePatient(Long id);
    Patient findPatientById(Long id);
    List<Patient> findAllPatients();
    List<Patient> searchPatients(String keyword);
}
