package cabinetMedical.dao;

import cabinetMedical.model.RendezVous;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class RendezVousDAO {
    private List<RendezVous> rendezVousList = new ArrayList<>();
    private Long nextId = 1L;

    public RendezVous save(RendezVous rendezVous) {
        if (rendezVous.getId() == null) {
            rendezVous.setId(nextId++);
            rendezVousList.add(rendezVous);
        } else {
            int index = findIndexById(rendezVous.getId());
            if (index != -1) {
                rendezVousList.set(index, rendezVous);
            }
        }
        return rendezVous;
    }

    public Optional<RendezVous> findById(Long id) {
        return rendezVousList.stream()
                .filter(rd -> rd.getId().equals(id))
                .findFirst();
    }

    public List<RendezVous> findAll() {
        return new ArrayList<>(rendezVousList);
    }

    public void delete(Long id) {
        rendezVousList.removeIf(rd -> rd.getId().equals(id));
    }

    public List<RendezVous> findByPatient(Long patientId) {
        return rendezVousList.stream()
                .filter(rd -> rd.getPatient().getId().equals(patientId))
                .collect(Collectors.toList());
    }

    public List<RendezVous> findByMedecin(Long medecinId) {
        return rendezVousList.stream()
                .filter(rd -> rd.getMedecin().getId().equals(medecinId))
                .collect(Collectors.toList());
    }

    public List<RendezVous> findByDate(LocalDateTime date) {
        LocalDateTime debut = date.toLocalDate().atStartOfDay();
        LocalDateTime fin = date.toLocalDate().atTime(23, 59, 59);
        return findByDateRange(debut, fin);
    }

    public List<RendezVous> findByDateRange(LocalDateTime debut, LocalDateTime fin) {
        return rendezVousList.stream()
                .filter(rd -> !rd.getDateHeure().isBefore(debut) && !rd.getDateHeure().isAfter(fin))
                .collect(Collectors.toList());
    }

    public List<RendezVous> findByStatut(String statut) {
        return rendezVousList.stream()
                .filter(rd -> rd.getStatut().equals(statut))
                .collect(Collectors.toList());
    }

    public List<RendezVous> findUpcoming() {
        return rendezVousList.stream()
                .filter(rd -> rd.getDateHeure().isAfter(LocalDateTime.now()) && 
                           rd.getStatut().equals("PROGRAMMÉ"))
                .collect(Collectors.toList());
    }

    public List<RendezVous> findToday() {
        LocalDateTime today = LocalDateTime.now();
        return findByDate(today);
    }

    public boolean isMedecinAvailable(Long medecinId, LocalDateTime dateTime, Integer duree) {
        LocalDateTime fin = dateTime.plusMinutes(duree);
        return rendezVousList.stream()
                .filter(rd -> rd.getMedecin().getId().equals(medecinId) &&
                           rd.getStatut().equals("PROGRAMMÉ"))
                .noneMatch(rd -> {
                    LocalDateTime rdDebut = rd.getDateHeure();
                    LocalDateTime rdFin = rdDebut.plusMinutes(rd.getDuree());
                    return (dateTime.isBefore(rdFin) && fin.isAfter(rdDebut));
                });
    }

    private int findIndexById(Long id) {
        for (int i = 0; i < rendezVousList.size(); i++) {
            if (rendezVousList.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }
}
