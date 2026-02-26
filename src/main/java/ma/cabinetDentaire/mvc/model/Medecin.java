package ma.cabinetDentaire.mvc.model;

import java.time.LocalDateTime;
import java.util.List;

public class Medecin {
    private Long id;
    private String nom;
    private String prenom;
    private String specialite;
    private String numeroRpps;
    private String telephone;
    private String email;
    private String adresse;
    private List<String> disponibilites;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Medecin() {
        this.isActive = true;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Medecin(String nom, String prenom, String specialite, String numeroRpps) {
        this();
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
        this.numeroRpps = numeroRpps;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    public String getNumeroRpps() { return numeroRpps; }
    public void setNumeroRpps(String numeroRpps) { this.numeroRpps = numeroRpps; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public List<String> getDisponibilites() { return disponibilites; }
    public void setDisponibilites(List<String> disponibilites) { this.disponibilites = disponibilites; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "Dr. " + nom + " " + prenom + " - " + specialite;
    }
}
