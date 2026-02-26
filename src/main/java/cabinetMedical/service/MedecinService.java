package cabinetMedical.service;

import cabinetMedical.dao.MedecinDAO;
import cabinetMedical.model.Medecin;
import java.util.List;
import java.util.Optional;

public class MedecinService {
    private MedecinDAO medecinDAO;

    public MedecinService(MedecinDAO medecinDAO) {
        this.medecinDAO = medecinDAO;
    }

    public Medecin createMedecin(Medecin medecin) {
        return medecinDAO.save(medecin);
    }

    public Medecin updateMedecin(Medecin medecin) {
        return medecinDAO.save(medecin);
    }

    public boolean deleteMedecin(Long id) {
        if (medecinDAO.findById(id).isPresent()) {
            medecinDAO.delete(id);
            return true;
        }
        return false;
    }

    public Optional<Medecin> findMedecinById(Long id) {
        return medecinDAO.findById(id);
    }

    public List<Medecin> findAllMedecins() {
        return medecinDAO.findAll();
    }

    public List<Medecin> findActiveMedecins() {
        return medecinDAO.findActive();
    }

    public List<Medecin> searchMedecins(String keyword) {
        return medecinDAO.search(keyword);
    }

    public List<Medecin> findMedecinsBySpecialite(String specialite) {
        return medecinDAO.findBySpecialite(specialite);
    }

    public List<Medecin> findMedecinsByNom(String nom) {
        return medecinDAO.findByNom(nom);
    }

    public Optional<Medecin> findMedecinByRpps(String numeroRpps) {
        return medecinDAO.findByRpps(numeroRpps);
    }

    public boolean isMedecinExists(Long id) {
        return medecinDAO.findById(id).isPresent();
    }

    public boolean isRppsUnique(String numeroRpps) {
        return !medecinDAO.findByRpps(numeroRpps).isPresent();
    }

    public long getTotalMedecinsCount() {
        return medecinDAO.findAll().size();
    }

    public long getActiveMedecinsCount() {
        return medecinDAO.findActive().size();
    }
}
