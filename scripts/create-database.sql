-- Script de création de la base de données MySQL
-- pour l'application Spring MVC Ressources

-- Création de la base de données si elle n'existe pas
CREATE DATABASE IF NOT EXISTS `springmvc_ressources` 
DEFAULT CHARACTER SET utf8mb4 
DEFAULT COLLATE utf8mb4_unicode_ci;

-- Utilisation de la base de données
USE `springmvc_ressources`;

-- Création de la table ressources
-- (Hibernate peut aussi la créer automatiquement avec hbm2ddl.auto=update)
CREATE TABLE IF NOT EXISTS `ressources` (
    `id` VARCHAR(50) NOT NULL PRIMARY KEY,
    `nom` VARCHAR(100) NOT NULL,
    `nature` VARCHAR(50) NOT NULL,
    `etat` BOOLEAN NOT NULL DEFAULT TRUE,
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    INDEX `idx_ressources_nature` (`nature`),
    INDEX `idx_ressources_etat` (`etat`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insertion de données de test
INSERT IGNORE INTO `ressources` (`id`, `nom`, `nature`, `etat`) VALUES
('RES001', 'Ordinateur portable Dell', 'Matériel', true),
('RES002', 'Licence Microsoft Office', 'Logiciel', true),
('RES003', 'Développeur Senior Java', 'Humaine', true),
('RES004', 'Budget Marketing Q1', 'Financière', false),
('RES005', 'Serveur Web Apache', 'Matériel', true),
('RES006', 'IDE IntelliJ IDEA', 'Logiciel', true),
('RES007', 'Chef de Projet', 'Humaine', false),
('RES008', 'Imprimante HP LaserJet', 'Matériel', true),
('RES009', 'Base de données MySQL', 'Logiciel', true),
('RES010', 'Financement Projet X', 'Financière', true);

-- Requêtes utiles pour la gestion des ressources

-- Compter le nombre total de ressources
-- SELECT COUNT(*) as total_ressources FROM ressources;

-- Ressources par nature
-- SELECT nature, COUNT(*) as nombre FROM ressources GROUP BY nature;

-- Ressources disponibles par nature
-- SELECT nature, COUNT(*) as nombre FROM ressources WHERE etat = true GROUP BY nature;

-- Ressources les plus récemment créées
-- SELECT * FROM ressources ORDER BY created_at DESC LIMIT 10;