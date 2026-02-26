package cabinetMedical.dao;

import cabinetMedical.model.Medecin;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MedecinDAO {
    private List<Medecin> medecins = new ArrayList<>();
    private Long nextId = 1L;

    public Medecin save(Medecin medecin) {
        if (medecin.getId() == null) {
            medecin.setId(nextId++);
            medecins.add(medecin);
        } else {
            int index = findIndexById(medecin.getId());
            if (index != -1) {
                medecins.set(index, medecin);
            }
        }
        return medecin;
    }

    public Optional<Medecin> findById(Long id) {
        return medecins.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst();
    }

    public List<Medecin> findAll() {
        return new ArrayList<>(medecins);
    }

    public List<Medecin> findActive() {
        return medecins.stream()
                .filter(Medecin::isActive)
                .collect(Collectors.toList());
    }

    public void delete(Long id) {
        medecins.removeIf(m -> m.getId().equals(id));
    }

    public List<Medecin> findBySpecialite(String specialite) {
        return medecins.stream()
                .filter(m -> m.getSpecialite() != null && 
                           m.getSpecialite().toLowerCase().contains(specialite.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Medecin> findByNom(String nom) {
        return medecins.stream()
                .filter(m -> m.getNom().toLowerCase().contains(nom.toLowerCase()))
                .collect(Collectors.toList());
    }

    public Optional<Medecin> findByRpps(String numeroRpps) {
        return medecins.stream()
                .filter(m -> m.getNumeroRpps() != null && m.getNumeroRpps().equals(numeroRpps))
                .findFirst();
    }

    public List<Medecin> search(String keyword) {
        return medecins.stream()
                .filter(m -> 
                    (m.getNom() != null && m.getNom().toLowerCase().contains(keyword.toLowerCase())) ||
                    (m.getPrenom() != null && m.getPrenom().toLowerCase().contains(keyword.toLowerCase())) ||
                    (m.getSpecialite() != null && m.getSpecialite().toLowerCase().contains(keyword.toLowerCase())) ||
                    (m.getNumeroRpps() != null && m.getNumeroRpps().contains(keyword))
                )
                .collect(Collectors.toList());
    }

    private int findIndexById(Long id) {
        for (int i = 0; i < medecins.size(); i++) {
            if (medecins.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }
}
