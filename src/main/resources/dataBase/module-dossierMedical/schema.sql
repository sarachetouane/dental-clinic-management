-- Module Dossier Médical Database Schema
-- Création des tables pour la gestion des dossiers médicaux

CREATE TABLE IF NOT EXISTS dossier_medical (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    id_patient BIGINT UNIQUE NOT NULL,
    numero_dossier VARCHAR(50) UNIQUE NOT NULL,
    date_ouverture DATE NOT NULL,
    allergie TEXT,
    antecedents_familiaux TEXT,
    antecedents_personnels TEXT,
    traitements_en_cours TEXT,
    notes_evolution TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (id_patient) REFERENCES patient(id)
);

CREATE TABLE IF NOT EXISTS consultation (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    id_dossier_medical BIGINT NOT NULL,
    id_medecin BIGINT NOT NULL,
    date_consultation DATE NOT NULL,
    motif_consultation VARCHAR(255) NOT NULL,
    diagnostic TEXT,
    traitement_prescrit TEXT,
    observations TEXT,
    prochaine_visite DATE,
    statut VARCHAR(20) DEFAULT 'TERMINÉ',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_dossier_medical) REFERENCES dossier_medical(id),
    FOREIGN KEY (id_medecin) REFERENCES medecin(id)
);

CREATE TABLE IF NOT EXISTS ordonnance (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    id_consultation BIGINT NOT NULL,
    date_ordonnance DATE NOT NULL,
    instructions TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_consultation) REFERENCES consultation(id)
);

CREATE TABLE IF NOT EXISTS prescription (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    id_ordonnance BIGINT NOT NULL,
    id_medicament BIGINT NOT NULL,
    posologie VARCHAR(100) NOT NULL,
    duree_traitement VARCHAR(50),
    instructions_supplementaires TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_ordonnance) REFERENCES ordonnance(id),
    FOREIGN KEY (id_medicament) REFERENCES medicament(id)
);

CREATE TABLE IF NOT EXISTS medicament (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nom_commercial VARCHAR(100) NOT NULL,
    nom_generique VARCHAR(100),
    dosage VARCHAR(50),
    forme VARCHAR(50),
    laboratoire VARCHAR(100),
    description TEXT,
    stock_actuel INT DEFAULT 0,
    stock_minimal INT DEFAULT 10,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS examen_complementaire (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    id_consultation BIGINT NOT NULL,
    type_examen VARCHAR(100) NOT NULL,
    resultat TEXT,
    date_examen DATE,
    fichier_resultat VARCHAR(255), -- chemin vers le fichier
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_consultation) REFERENCES consultation(id)
);

-- Index pour optimisation
CREATE INDEX idx_dossier_medical_patient ON dossier_medical(id_patient);
CREATE INDEX idx_consultation_dossier ON consultation(id_dossier_medical);
CREATE INDEX idx_consultation_medecin ON consultation(id_medecin);
CREATE INDEX idx_consultation_date ON consultation(date_consultation);
CREATE INDEX idx_ordonnance_consultation ON ordonnance(id_consultation);
CREATE INDEX idx_prescription_ordonnance ON prescription(id_ordonnance);
CREATE INDEX idx_prescription_medicament ON prescription(id_medicament);
