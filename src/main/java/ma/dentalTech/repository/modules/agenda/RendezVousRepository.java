package ma.dentalTech.repository.modules.agenda;

import ma.dentalTech.entities.RendezVous;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

public class RendezVousRepository {
    private List<RendezVous> rendezVousList = new ArrayList<>();
    private Long nextId = 1L;

    public RendezVous save(RendezVous rendezVous) {
        if (rendezVous.getId() == null) {
            rendezVous.setId(nextId++);
        }
        rendezVousList.add(rendezVous);
        return rendezVous;
    }

    public RendezVous findById(Long id) {
        return rendezVousList.stream()
                .filter(rd -> rd.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<RendezVous> findAll() {
        return new ArrayList<>(rendezVousList);
    }

    public List<RendezVous> findByPatient(Long patientId) {
        return rendezVousList.stream()
                .filter(rd -> rd.getPatient().getId().equals(patientId))
                .toList();
    }

    public List<RendezVous> findByMedecin(Long medecinId) {
        return rendezVousList.stream()
                .filter(rd -> rd.getMedecin().getId().equals(medecinId))
                .toList();
    }

    public List<RendezVous> findByDateRange(LocalDateTime debut, LocalDateTime fin) {
        return rendezVousList.stream()
                .filter(rd -> !rd.getDateHeure().isBefore(debut) && !rd.getDateHeure().isAfter(fin))
                .toList();
    }

    public void delete(Long id) {
        rendezVousList.removeIf(rd -> rd.getId().equals(id));
    }

    public List<RendezVous> findByStatut(String statut) {
        return rendezVousList.stream()
                .filter(rd -> rd.getStatut().equals(statut))
                .toList();
    }
}
