package ma.cabinetDentaire.mvc.model;

import java.time.LocalDateTime;

public class RendezVous {
    private Long id;
    private Patient patient;
    private Medecin medecin;
    private LocalDateTime dateHeure;
    private String motif;
    private String statut; // "PROGRAMMÉ", "ANNULÉ", "TERMINÉ", "EN COURS"
    private String notes;
    private Integer duree; // en minutes
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public RendezVous() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.statut = "PROGRAMMÉ";
        this.duree = 30; // durée par défaut 30 minutes
    }

    public RendezVous(Patient patient, Medecin medecin, LocalDateTime dateHeure, String motif) {
        this();
        this.patient = patient;
        this.medecin = medecin;
        this.dateHeure = dateHeure;
        this.motif = motif;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public Medecin getMedecin() { return medecin; }
    public void setMedecin(Medecin medecin) { this.medecin = medecin; }

    public LocalDateTime getDateHeure() { return dateHeure; }
    public void setDateHeure(LocalDateTime dateHeure) { this.dateHeure = dateHeure; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Integer getDuree() { return duree; }
    public void setDuree(Integer duree) { this.duree = duree; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "RDV: " + patient + " avec Dr. " + medecin.getPrenom() + " " + medecin.getNom() + 
               " le " + dateHeure.toLocalDate() + " à " + dateHeure.toLocalTime();
    }
}
