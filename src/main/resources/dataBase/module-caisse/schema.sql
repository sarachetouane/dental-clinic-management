-- Module Caisse Database Schema
-- Création des tables pour la gestion de la caisse du cabinet dentaire

CREATE TABLE IF NOT EXISTS facture (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    numero_facture VARCHAR(50) UNIQUE NOT NULL,
    id_patient BIGINT NOT NULL,
    id_medecin BIGINT NOT NULL,
    date_facture DATE NOT NULL,
    montant_total DECIMAL(10,2) NOT NULL,
    montant_paye DECIMAL(10,2) DEFAULT 0.00,
    montant_restant DECIMAL(10,2) GENERATED ALWAYS AS (montant_total - montant_paye) STORED,
    statut VARCHAR(20) DEFAULT 'IMPAYÉ',
    mode_paiement VARCHAR(50),
    date_paiement DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (id_patient) REFERENCES patient(id),
    FOREIGN KEY (id_medecin) REFERENCES medecin(id)
);

CREATE TABLE IF NOT EXISTS ligne_facture (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    id_facture BIGINT NOT NULL,
    description VARCHAR(255) NOT NULL,
    quantite INT DEFAULT 1,
    prix_unitaire DECIMAL(10,2) NOT NULL,
    montant_total DECIMAL(10,2) GENERATED ALWAYS AS (quantite * prix_unitaire) STORED,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_facture) REFERENCES facture(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS paiement (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    id_facture BIGINT NOT NULL,
    montant DECIMAL(10,2) NOT NULL,
    mode_paiement VARCHAR(50) NOT NULL,
    date_paiement DATE NOT NULL,
    reference_paiement VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_facture) REFERENCES facture(id)
);

CREATE TABLE IF NOT EXISTS acte_medical (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(20) UNIQUE NOT NULL,
    nom VARCHAR(100) NOT NULL,
    description TEXT,
    prix_standard DECIMAL(10,2) NOT NULL,
    duree_estimee INT, -- en minutes
    categorie VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Index pour optimisation
CREATE INDEX idx_facture_patient ON facture(id_patient);
CREATE INDEX idx_facture_medecin ON facture(id_medecin);
CREATE INDEX idx_facture_date ON facture(date_facture);
CREATE INDEX idx_paiement_facture ON paiement(id_facture);
CREATE INDEX idx_ligne_facture_facture ON ligne_facture(id_facture);
