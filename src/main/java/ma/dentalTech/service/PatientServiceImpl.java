package ma.dentalTech.service;

import ma.dentalTech.entities.users.Patient;
import ma.dentalTech.repository.modules.users.impl.service.UserServiceImpl;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PatientServiceImpl implements PatientService {
    private UserServiceImpl userService;

    public PatientServiceImpl(UserServiceImpl userService) {
        this.userService = userService;
    }

    @Override
    public Patient savePatient(Patient patient) {
        return userService.savePatient(patient);
    }

    @Override
    public Patient updatePatient(Patient patient) {
        return userService.savePatient(patient);
    }

    @Override
    public void deletePatient(Long id) {
        userService.deletePatient(id);
    }

    @Override
    public Patient findPatientById(Long id) {
        Optional<Patient> patient = userService.findPatientById(id);
        return patient.orElse(null);
    }

    @Override
    public List<Patient> findAllPatients() {
        return userService.findAllPatients();
    }

    @Override
    public List<Patient> searchPatients(String keyword) {
        return userService.findAllPatients().stream()
                .filter(p -> p.getNom().toLowerCase().contains(keyword.toLowerCase()) ||
                           p.getPrenom().toLowerCase().contains(keyword.toLowerCase()) ||
                           (p.getTelephone() != null && p.getTelephone().contains(keyword)))
                .collect(Collectors.toList());
    }
}
