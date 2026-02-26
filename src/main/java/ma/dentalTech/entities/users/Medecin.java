package ma.dentalTech.entities.users;

import java.util.List;

public class Medecin {
    private Long id;
    private String nom;
    private String prenom;
    private String specialite;
    private String telephone;
    private String email;
    private String adresse;
    private List<String> disponibilites;

    public Medecin() {}

    public Medecin(String nom, String prenom, String specialite, String telephone, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
        this.telephone = telephone;
        this.email = email;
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

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public List<String> getDisponibilites() { return disponibilites; }
    public void setDisponibilites(List<String> disponibilites) { this.disponibilites = disponibilites; }

    @Override
    public String toString() {
        return "Dr. " + nom + " " + prenom + " - " + specialite;
    }
}
