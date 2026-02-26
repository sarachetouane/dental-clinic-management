package ma.dentalTech.entities.users;

import java.time.LocalDate;

/**
 * Entité représentant un administrateur du système.
 */
public class Admin extends Staff {

    public Admin() {
        super();
    }

    public Admin(Double salaire, Double prime, LocalDate dateRecrutement, Integer soldeCongé) {
        super(salaire, prime, dateRecrutement, soldeCongé);
    }

    @Override
    public String toString() {
        return """
            Admin {
                id = %d,
                nom = '%s',
                email = '%s'
            }
            """.formatted(getId(), getNom(), getEmail());
    }
}
