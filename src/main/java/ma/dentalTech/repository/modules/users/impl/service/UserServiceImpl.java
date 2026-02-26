package ma.dentalTech.repository.modules.users.impl.service;

import ma.dentalTech.entities.users.Patient;
import ma.dentalTech.entities.users.Medecin;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserServiceImpl {
    private List<Patient> patients = new ArrayList<>();
    private List<Medecin> medecins = new ArrayList<>();
    private Long nextPatientId = 1L;
    private Long nextMedecinId = 1L;

    // Patient operations
    public Patient savePatient(Patient patient) {
        if (patient.getId() == null) {
            patient.setId(nextPatientId++);
            patients.add(patient);
        } else {
            int index = findPatientIndex(patient.getId());
            if (index != -1) {
                patients.set(index, patient);
            }
        }
        return patient;
    }

    public Optional<Patient> findPatientById(Long id) {
        return patients.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public List<Patient> findAllPatients() {
        return new ArrayList<>(patients);
    }

    public void deletePatient(Long id) {
        patients.removeIf(p -> p.getId().equals(id));
    }

    private int findPatientIndex(Long id) {
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    // Medecin operations
    public Medecin saveMedecin(Medecin medecin) {
        if (medecin.getId() == null) {
            medecin.setId(nextMedecinId++);
            medecins.add(medecin);
        } else {
            int index = findMedecinIndex(medecin.getId());
            if (index != -1) {
                medecins.set(index, medecin);
            }
        }
        return medecin;
    }

    public Optional<Medecin> findMedecinById(Long id) {
        return medecins.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst();
    }

    public List<Medecin> findAllMedecins() {
        return new ArrayList<>(medecins);
    }

    public void deleteMedecin(Long id) {
        medecins.removeIf(m -> m.getId().equals(id));
    }

    private int findMedecinIndex(Long id) {
        for (int i = 0; i < medecins.size(); i++) {
            if (medecins.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }
}
