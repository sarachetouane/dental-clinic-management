package ma.cabinetDentaire.dao;

import ma.cabinetDentaire.mvc.model.Patient;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PatientDAO {
    private List<Patient> patients = new ArrayList<>();
    private Long nextId = 1L;

    public Patient save(Patient patient) {
        if (patient.getId() == null) {
            patient.setId(nextId++);
            patients.add(patient);
        } else {
            int index = findIndexById(patient.getId());
            if (index != -1) {
                patients.set(index, patient);
            }
        }
        return patient;
    }

    public Optional<Patient> findById(Long id) {
        return patients.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    public List<Patient> findAll() {
        return new ArrayList<>(patients);
    }

    public void delete(Long id) {
        patients.removeIf(p -> p.getId().equals(id));
    }

    public List<Patient> findByNom(String nom) {
        return patients.stream()
                .filter(p -> p.getNom().toLowerCase().contains(nom.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Patient> findByPrenom(String prenom) {
        return patients.stream()
                .filter(p -> p.getPrenom().toLowerCase().contains(prenom.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Patient> findByTelephone(String telephone) {
        return patients.stream()
                .filter(p -> p.getTelephone() != null && p.getTelephone().contains(telephone))
                .collect(Collectors.toList());
    }

    public List<Patient> search(String keyword) {
        return patients.stream()
                .filter(p -> 
                    (p.getNom() != null && p.getNom().toLowerCase().contains(keyword.toLowerCase())) ||
                    (p.getPrenom() != null && p.getPrenom().toLowerCase().contains(keyword.toLowerCase())) ||
                    (p.getTelephone() != null && p.getTelephone().contains(keyword)) ||
                    (p.getEmail() != null && p.getEmail().toLowerCase().contains(keyword.toLowerCase()))
                )
                .collect(Collectors.toList());
    }

    private int findIndexById(Long id) {
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }
}
