package cabinetMedical.service;

import cabinetMedical.dao.RendezVousDAO;
import cabinetMedical.model.RendezVous;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class RendezVousService {
    private RendezVousDAO rendezVousDAO;

    public RendezVousService(RendezVousDAO rendezVousDAO) {
        this.rendezVousDAO = rendezVousDAO;
    }

    public RendezVous createRendezVous(RendezVous rendezVous) {
        return rendezVousDAO.save(rendezVous);
    }

    public RendezVous updateRendezVous(RendezVous rendezVous) {
        return rendezVousDAO.save(rendezVous);
    }

    public boolean deleteRendezVous(Long id) {
        if (rendezVousDAO.findById(id).isPresent()) {
            rendezVousDAO.delete(id);
            return true;
        }
        return false;
    }

    public Optional<RendezVous> findRendezVousById(Long id) {
        return rendezVousDAO.findById(id);
    }

    public List<RendezVous> findAllRendezVous() {
        return rendezVousDAO.findAll();
    }

    public List<RendezVous> findRendezVousByPatient(Long patientId) {
        return rendezVousDAO.findByPatient(patientId);
    }

    public List<RendezVous> findRendezVousByMedecin(Long medecinId) {
        return rendezVousDAO.findByMedecin(medecinId);
    }

    public List<RendezVous> findRendezVousByDate(LocalDateTime date) {
        return rendezVousDAO.findByDate(date);
    }

    public List<RendezVous> findRendezVousByDateRange(LocalDateTime debut, LocalDateTime fin) {
        return rendezVousDAO.findByDateRange(debut, fin);
    }

    public List<RendezVous> findRendezVousByStatut(String statut) {
        return rendezVousDAO.findByStatut(statut);
    }

    public List<RendezVous> findUpcomingRendezVous() {
        return rendezVousDAO.findUpcoming();
    }

    public List<RendezVous> findTodayRendezVous() {
        return rendezVousDAO.findToday();
    }

    public boolean isMedecinAvailable(Long medecinId, LocalDateTime dateTime, Integer duree) {
        return rendezVousDAO.isMedecinAvailable(medecinId, dateTime, duree);
    }

    public boolean annulerRendezVous(Long id) {
        Optional<RendezVous> rdv = rendezVousDAO.findById(id);
        if (rdv.isPresent()) {
            rdv.get().setStatut("ANNULÉ");
            rendezVousDAO.save(rdv.get());
            return true;
        }
        return false;
    }

    public boolean terminerRendezVous(Long id) {
        Optional<RendezVous> rdv = rendezVousDAO.findById(id);
        if (rdv.isPresent()) {
            rdv.get().setStatut("TERMINÉ");
            rendezVousDAO.save(rdv.get());
            return true;
        }
        return false;
    }

    public boolean commencerRendezVous(Long id) {
        Optional<RendezVous> rdv = rendezVousDAO.findById(id);
        if (rdv.isPresent()) {
            rdv.get().setStatut("EN COURS");
            rendezVousDAO.save(rdv.get());
            return true;
        }
        return false;
    }

    public long getTotalRendezVousCount() {
        return rendezVousDAO.findAll().size();
    }

    public long getTodayRendezVousCount() {
        return rendezVousDAO.findToday().size();
    }

    public long getUpcomingRendezVousCount() {
        return rendezVousDAO.findUpcoming().size();
    }
}
