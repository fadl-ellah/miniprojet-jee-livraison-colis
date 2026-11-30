USE livraison;

INSERT INTO utilisateur (nom_utilisateur, sel, mot_de_passe_hash, role) VALUES
('admin',   'sel_admin_01',   SHA2(CONCAT('sel_admin_01','admin123'),256),     'ADMIN'),
('employe', 'sel_employe_01', SHA2(CONCAT('sel_employe_01','employe123'),256), 'EMPLOYE');

INSERT INTO livreur (nom, telephone) VALUES
('Youssef El Amrani', '0661234501'),
('Karim Bennani',     '0662345602'),
('Salma Idrissi',     '0663456703'),
('Hamza Alaoui',      '0664567804'),
('Nadia Tazi',        '0665678905'),
('Omar Berrada',      '0666789006'),
('Imane Chraibi',     '0667890107'),
('Rachid Lahlou',     '0668901208'),
('Soufiane Fassi',    '0669012309'),
('Hajar Mansouri',    '0660123410'),
('Mehdi Ouazzani',    '0661122334');

INSERT INTO tournee (date_tournee, ville, livreur_id) VALUES
(CURDATE(),'MARRAKECH', 1),
(CURDATE(),'SAFI',      2),
(CURDATE() - INTERVAL 1 DAY, 'CASABLANCA', 3),
(CURDATE() - INTERVAL 1 DAY, 'AGADIR',    4),
(CURDATE() - INTERVAL 2 DAY, 'RABAT',     5),
(CURDATE() - INTERVAL 2 DAY, 'FES',       6),
(CURDATE() - INTERVAL 3 DAY, 'TANGER',    7),
(CURDATE() - INTERVAL 3 DAY, 'MARRAKECH', 8),
(CURDATE() + INTERVAL 1 DAY, 'SAFI',      9),
(CURDATE() + INTERVAL 1 DAY, 'CASABLANCA', 10);

INSERT INTO colis (numero_suivi, expediteur, destinataire, adresse, ville, livre, tournee_id) VALUES
('P-001', 'Atlas Electro',          'Fatima Zahra',    '12 Rue Mohammed V',         'MARRAKECH',  TRUE,  1),
('P-002', 'Librairie Najah',        'Said Benali',     '45 Avenue Hassan II',       'MARRAKECH',  TRUE,  1),
('P-003', 'Pharmacie Menara',       'Leila Amrani',    '8 Rue de la Liberte',       'MARRAKECH',  FALSE, 1),
('P-004', 'Boutique Medina',        'Anas Kabbaj',     '23 Rue Bab Doukkala',       'MARRAKECH',  FALSE, 1),
('P-005', 'Poterie Safi',           'Brahim Ziani',    '5 Rue de la Poterie',       'SAFI',       TRUE,  2),
('P-006', 'Conserverie Atlantique', 'Khadija Rami',    '17 Avenue Zerktouni',       'SAFI',       FALSE, 2),
('P-007', 'Sardine Export',         'Yassine Haddad',  '9 Rue du Port',             'SAFI',       FALSE, 2),
('P-008', 'Telecom Shop',           'Amine Tahiri',    '101 Boulevard Zerktouni',   'CASABLANCA', TRUE,  3),
('P-009', 'Cafe Central',           'Sara Belkadi',    '33 Rue Ibnou Tofail',       'CASABLANCA', TRUE,  3),
('P-010', 'Mode Maarif',            'Driss Kettani',   '7 Rue Mustapha El Maani',   'CASABLANCA', TRUE,  3),
('P-011', 'Cooperative Argan',      'Malika Aziz',     '14 Avenue Moulay Abdellah', 'AGADIR',     TRUE,  4),
('P-012', 'Surf Shop',              'Tarik Oulad',     '6 Rue Yaacoub El Mansour',  'AGADIR',     FALSE, 4),
('P-013', 'Fournitures Bureau',     'Zineb Sbai',      '22 Avenue Mohammed VI',     'RABAT',      TRUE,  5),
('P-014', 'Librairie Al Maarif',    'Walid Cherkaoui', '11 Rue Al Yamama',          'RABAT',      FALSE, 5),
('P-015', 'Tannerie Chouara',       'Hind Filali',     '3 Rue Talaa Kebira',        'FES',        FALSE, 6),
('P-016', 'Logistique Tanger',      'Reda Benjelloun', '19 Boulevard Pasteur',      'TANGER',     TRUE,  7),
('P-017', 'Cafe Hafa',              'Ilham Moussaoui', '4 Rue de la Kasbah',        'TANGER',     TRUE,  7),
('P-018', 'Souk Artisans',          'Mourad Skalli',   '28 Rue Riad Zitoun',        'MARRAKECH',  FALSE, 8),
('P-019', 'Distribution Casa',      'Nawal Berrada',   '15 Rue Allal Ben Abdellah', 'CASABLANCA', FALSE, 10),
('P-020', 'Distribution Casa',      'Hicham Lamrani',  '62 Boulevard Anfa',         'CASABLANCA', FALSE, 10),
('P-021', 'Distribution Casa',      'Salima Ouali',    '8 Rue Abou Dhabi',          'CASABLANCA', FALSE, 10),
('P-022', 'Distribution Casa',      'Adil Rhazi',      '40 Rue Jean Jaures',        'CASABLANCA', FALSE, 10),
('P-023', 'Distribution Casa',      'Asmae Daoudi',    '27 Avenue des FAR',         'CASABLANCA', FALSE, 10),
('P-024', 'Distribution Casa',      'Fouad Kassimi',   '3 Rue Ibn Batouta',         'CASABLANCA', FALSE, 10),
('P-025', 'Distribution Casa',      'Naima Bouzidi',   '90 Boulevard Ghandi',       'CASABLANCA', FALSE, 10),
('P-026', 'Distribution Casa',      'Samir Hakimi',    '12 Rue Normandie',          'CASABLANCA', FALSE, 10),
('P-027', 'Distribution Casa',      'Loubna Zouiten',  '55 Rue Moulay Youssef',     'CASABLANCA', FALSE, 10),
('P-028', 'Poterie Safi',           'Jamal Ettaoussi', '21 Rue de la Corniche',     'SAFI',       FALSE, NULL),
('P-029', 'Mode Maarif',            'Rim Chaoui',      '14 Rue Ghandi',             'CASABLANCA', FALSE, NULL),
('P-030', 'Cafe Central',           'Ayoub Tounsi',    '36 Boulevard Bir Anzarane', 'CASABLANCA', FALSE, NULL);


