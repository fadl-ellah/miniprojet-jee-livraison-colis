CREATE DATABASE IF NOT EXISTS livraison CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE livraison;

CREATE USER IF NOT EXISTS 'livraison_app'@'localhost' IDENTIFIED BY 'mot_de_passe_exemple';
GRANT SELECT, INSERT, UPDATE, DELETE ON livraison.* TO 'livraison_app'@'localhost';

DROP TABLE IF EXISTS colis;
DROP TABLE IF EXISTS tournee;
DROP TABLE IF EXISTS utilisateur;
DROP TABLE IF EXISTS livreur;

CREATE TABLE livreur (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom       VARCHAR(100) NOT NULL,
    telephone VARCHAR(20)  NOT NULL
);

CREATE TABLE tournee (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    date_tournee DATE        NOT NULL,
    ville        VARCHAR(30) NOT NULL,
    livreur_id   BIGINT      NOT NULL,
    CONSTRAINT fk_tournee_livreur FOREIGN KEY (livreur_id) REFERENCES livreur(id)
);

CREATE TABLE colis (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_suivi  VARCHAR(30)  NOT NULL UNIQUE,
    expediteur    VARCHAR(100) NOT NULL,
    destinataire  VARCHAR(100) NOT NULL,
    adresse       VARCHAR(200) NOT NULL,
    ville         VARCHAR(30)  NOT NULL,
    livre         BOOLEAN      NOT NULL DEFAULT FALSE,
    tournee_id    BIGINT       NULL,
    date_creation DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_colis_tournee FOREIGN KEY (tournee_id) REFERENCES tournee(id)
);

CREATE TABLE utilisateur (
    id                BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom_utilisateur   VARCHAR(50) NOT NULL UNIQUE,
    sel               VARCHAR(32) NOT NULL,
    mot_de_passe_hash CHAR(64)    NOT NULL,
    role              ENUM('ADMIN','EMPLOYE') NOT NULL
);
