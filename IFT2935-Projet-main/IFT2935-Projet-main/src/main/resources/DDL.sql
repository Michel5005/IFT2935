-- =========================================
-- DDL - Projet IFT2935
-- Système de vente conditionnelle
-- PostgreSQL
-- =========================================

DROP TABLE IF EXISTS appartient_a CASCADE;
DROP TABLE IF EXISTS affiche CASCADE;
DROP TABLE IF EXISTS offre CASCADE;
DROP TABLE IF EXISTS estimation CASCADE;
DROP TABLE IF EXISTS categorie CASCADE;
DROP TABLE IF EXISTS produit CASCADE;
DROP TABLE IF EXISTS annonceur CASCADE;
DROP TABLE IF EXISTS acheteur CASCADE;
DROP TABLE IF EXISTS expert CASCADE;
DROP TABLE IF EXISTS utilisateur CASCADE;


-- =========================================
-- TABLES DE BASE
-- =========================================

CREATE TABLE utilisateur (
    id_util      INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pseudo       VARCHAR(50) NOT NULL UNIQUE,
    mdp          VARCHAR(255) NOT NULL
);

CREATE TABLE annonceur (
    id_util      INT PRIMARY KEY,
    CONSTRAINT fk_annonceur_utilisateur
        FOREIGN KEY (id_util)
        REFERENCES utilisateur(id_util)
        ON DELETE CASCADE
);

CREATE TABLE expert (
    id_util      INT PRIMARY KEY,
    CONSTRAINT fk_expert_utilisateur
        FOREIGN KEY (id_util)
        REFERENCES utilisateur(id_util)
        ON DELETE CASCADE
);

CREATE TABLE acheteur (
    id_util      INT PRIMARY KEY,
    CONSTRAINT fk_acheteur_utilisateur
        FOREIGN KEY (id_util)
        REFERENCES utilisateur(id_util)
        ON DELETE CASCADE
);

CREATE TABLE produit (
    id_prod          INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    spec             TEXT,
    nom              VARCHAR(100) NOT NULL,
    prix_souhaite    NUMERIC(10,2) NOT NULL CHECK (prix_souhaite >= 0)
);

CREATE TABLE categorie (
    id_cat        INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nom_cat       VARCHAR(100) NOT NULL UNIQUE,
    description   TEXT
);


-- =========================================
-- ASSOCIATIONS / TABLES LIÉES
-- =========================================

-- Un produit peut appartenir à plusieurs catégories
-- Une catégorie peut contenir plusieurs produits
CREATE TABLE appartient_a (
    id_prod       INT NOT NULL,
    id_cat        INT NOT NULL,
    PRIMARY KEY (id_prod, id_cat),

    CONSTRAINT fk_appartient_produit
        FOREIGN KEY (id_prod)
        REFERENCES produit(id_prod)
        ON DELETE CASCADE,

    CONSTRAINT fk_appartient_categorie
        FOREIGN KEY (id_cat)
        REFERENCES categorie(id_cat)
        ON DELETE CASCADE
);

-- Chaque produit est affiché une seule fois
CREATE TABLE affiche (
    date_aff      DATE NOT NULL,
    id_prod       INT PRIMARY KEY,
    id_ann        INT NOT NULL,

    CONSTRAINT fk_affiche_produit
        FOREIGN KEY (id_prod)
        REFERENCES produit(id_prod)
        ON DELETE CASCADE,

    CONSTRAINT fk_affiche_annonceur
        FOREIGN KEY (id_ann)
        REFERENCES annonceur(id_util)
        ON DELETE CASCADE
);

-- Une estimation par produit
CREATE TABLE estimation (
    montant_est   NUMERIC(10,2) NOT NULL CHECK (montant_est >= 0),
    statut_est    VARCHAR(20) NOT NULL
                  CHECK (statut_est IN ('en_attente', 'acceptee', 'refusee')),
    date_est      DATE NOT NULL,
    id_prod       INT PRIMARY KEY,
    id_exp        INT NOT NULL,

    CONSTRAINT fk_estimation_produit
        FOREIGN KEY (id_prod)
        REFERENCES produit(id_prod)
        ON DELETE CASCADE,

    CONSTRAINT fk_estimation_expert
        FOREIGN KEY (id_exp)
        REFERENCES expert(id_util)
        ON DELETE CASCADE
);

CREATE TABLE offre (
    id_offre      INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    montant       NUMERIC(10,2) NOT NULL CHECK (montant >= 0),
    statut        VARCHAR(20) NOT NULL
                  CHECK (statut IN ('en_attente', 'acceptee', 'refusee', 'conclue')),
    date_off      DATE NOT NULL,
    id_prod       INT NOT NULL,
    id_ach        INT NOT NULL,

    CONSTRAINT fk_offre_produit
        FOREIGN KEY (id_prod)
        REFERENCES produit(id_prod)
        ON DELETE CASCADE,

    CONSTRAINT fk_offre_acheteur
        FOREIGN KEY (id_ach)
        REFERENCES acheteur(id_util)
        ON DELETE CASCADE
);
