-- UTILISATEURS (55 entrées)
INSERT INTO utilisateur (pseudo, mdp) VALUES
('alice', 'pass1'),
('bob', 'pass2'),
('charlie', 'pass3'),
('user4', 'pass4'),
('user5', 'pass5'),
('user6', 'pass6'),
('user7', 'pass7'),
('user8', 'pass8'),
('user9', 'pass9'),
('user10', 'pass10'),
('user11', 'pass11'),
('user12', 'pass12'),
('user13', 'pass13'),
('user14', 'pass14'),
('user15', 'pass15'),
('user16', 'pass16'),
('user17', 'pass17'),
('user18', 'pass18'),
('user19', 'pass19'),
('user20', 'pass20'),
('user21', 'pass21'),
('user22', 'pass22'),
('user23', 'pass23'),
('user24', 'pass24'),
('user25', 'pass25'),
('user26', 'pass26'),
('user27', 'pass27'),
('user28', 'pass28'),
('user29', 'pass29'),
('user30', 'pass30'),
('user31', 'pass31'),
('user32', 'pass32'),
('user33', 'pass33'),
('user34', 'pass34'),
('user35', 'pass35'),
('user36', 'pass36'),
('user37', 'pass37'),
('user38', 'pass38'),
('user39', 'pass39'),
('user40', 'pass40'),
('user41', 'pass41'),
('user42', 'pass42'),
('user43', 'pass43'),
('user44', 'pass44'),
('user45', 'pass45'),
('user46', 'pass46'),
('user47', 'pass47'),
('user48', 'pass48'),
('user49', 'pass49'),
('user50', 'pass50'),
('user51', 'pass51'),
('user52', 'pass52'),
('user53', 'pass53'),
('user54', 'pass54'),
('user55', 'pass55');

-- ROLES
-- ANNONCEURS (1–20)
INSERT INTO annonceur VALUES
(1),(2),(3),(4),(5),(6),(7),(8),(9),(10),
(11),(12),(13),(14),(15),(16),(17),(18),(19),(20);

-- ACHETEURS (21–40)
INSERT INTO acheteur VALUES
(21),(22),(23),(24),(25),(26),(27),(28),(29),(30),
(31),(32),(33),(34),(35),(36),(37),(38),(39),(40);

-- EXPERTS (41–55)
INSERT INTO expert VALUES
(41),(42),(43),(44),(45),(46),(47),(48),(49),(50),
(51),(52),(53),(54),(55);

-- PRODUITS (55 entrées)
INSERT INTO produit (spec, nom, prix_souhaite) VALUES
('Laptop gaming', 'Laptop', 1200),
('Chaise bureau', 'Chair', 150),
('Smartphone Android', 'Phone', 800),
('Table en bois massif', 'Table', 400),
('Écran 27 pouces', 'Monitor', 300),
('Clavier mécanique', 'Keyboard', 120),
('Souris gaming', 'Mouse', 80),
('Casque audio', 'Headphones', 200),
('Lampe LED', 'Lamp', 40),
('Canapé 3 places', 'Sofa', 900),
('Lit double', 'Bed', 700),
('Armoire', 'Wardrobe', 500),
('Table basse', 'Coffee Table', 180),
('Chaise cuisine', 'Kitchen Chair', 90),
('Four micro-ondes', 'Microwave', 150),
('Réfrigérateur', 'Fridge', 1000),
('Machine à café', 'Coffee Machine', 250),
('Télévision 55 pouces', 'TV', 1100),
('Console de jeu', 'Game Console', 600),
('Manette sans fil', 'Controller', 70),
('Imprimante', 'Printer', 200),
('Scanner', 'Scanner', 180),
('Disque dur externe', 'External HDD', 130),
('SSD 1TB', 'SSD', 180),
('Carte graphique', 'GPU', 900),
('Processeur', 'CPU', 400),
('Carte mère', 'Motherboard', 250),
('RAM 16GB', 'RAM', 150),
('Routeur WiFi', 'Router', 120),
('Switch réseau', 'Network Switch', 100),
('Projecteur', 'Projector', 500),
('Chaise ergonomique', 'Ergo Chair', 350),
('Bureau assis-debout', 'Standing Desk', 600),
('Table pliante', 'Folding Table', 120),
('Ventilateur', 'Fan', 60),
('Climatiseur portable', 'AC Unit', 450),
('Radiateur', 'Heater', 200),
('Aspirateur', 'Vacuum', 300),
('Laveuse', 'Washer', 800),
('Sécheuse', 'Dryer', 750),
('Cuisinière', 'Stove', 900),
('Grille-pain', 'Toaster', 40),
('Mixeur', 'Blender', 90),
('Bouilloire', 'Kettle', 50),
('Montre connectée', 'Smartwatch', 300),
('Tablette', 'Tablet', 500),
('Caméra DSLR', 'Camera', 1200),
('Objectif photo', 'Lens', 700),
('Trépied', 'Tripod', 150),
('Sac à dos', 'Backpack', 80),
('Valise', 'Suitcase', 200),
('Chaussures sport', 'Sneakers', 150),
('Veste hiver', 'Winter Jacket', 250),
('Vélo', 'Bicycle', 700),
('Tapis de yoga', 'Yoga Mat', 40);

-- CATEGORIES
INSERT INTO categorie (nom_cat, description) VALUES
('Electronique', 'Appareils électroniques'),
('Informatique', 'Composants et accessoires informatiques'),
('Audio', 'Équipements audio'),
('Vidéo', 'Télévision et projection'),
('Mobilier', 'Meubles'),
('Électroménager', 'Appareils domestiques'),
('Réseau', 'Équipements réseau'),
('Photographie', 'Caméras et accessoires'),
('Vêtements', 'Habits'),
('Sport', 'Articles de sport');

-- RELATIONS
INSERT INTO appartient_a (id_prod, id_cat) VALUES
(1,2),(1,1),
(2,5),
(3,1),
(4,5),
(5,2),
(6,2),
(7,2),
(8,3),
(9,1),
(10,5),
(11,5),
(12,5),
(13,5),
(14,5),
(15,6),
(16,6),
(17,6),
(18,4),
(19,1),
(20,1),
(21,2),
(22,2),
(23,2),
(24,2),
(25,2),
(26,2),
(27,2),
(28,2),
(29,7),
(30,7),
(31,4),
(32,5),
(33,5),
(34,5),
(35,6),
(36,6),
(37,6),
(38,6),
(39,6),
(40,6),
(41,6),
(42,6),
(43,6),
(44,6),
(45,1),
(46,1),
(47,8),
(48,8),
(49,8),
(50,9),
(51,9),
(52,9),
(53,9),
(54,9),
(55,10);

-- AFFICHAGE (55 entrées)
INSERT INTO affiche (date_aff, id_prod, id_ann) VALUES
('2026-04-01', 1, 1),
('2026-04-01', 2, 2),
('2026-04-01', 3, 3),
('2026-04-01', 4, 4),
('2026-04-01', 5, 5),
('2026-04-02', 6, 6),
('2026-04-02', 7, 7),
('2026-04-02', 8, 8),
('2026-04-02', 9, 9),
('2026-04-02', 10, 10),
('2026-04-03', 11, 11),
('2026-04-03', 12, 12),
('2026-04-03', 13, 13),
('2026-04-03', 14, 14),
('2026-04-03', 15, 15),
('2026-04-04', 16, 16),
('2026-04-04', 17, 17),
('2026-04-04', 18, 18),
('2026-04-04', 19, 19),
('2026-04-04', 20, 20),
('2026-04-05', 21, 1),
('2026-04-05', 22, 2),
('2026-04-05', 23, 3),
('2026-04-05', 24, 4),
('2026-04-05', 25, 5),
('2026-04-06', 26, 6),
('2026-04-06', 27, 7),
('2026-04-06', 28, 8),
('2026-04-06', 29, 9),
('2026-04-06', 30, 10),
('2026-04-07', 31, 11),
('2026-04-07', 32, 12),
('2026-04-07', 33, 13),
('2026-04-07', 34, 14),
('2026-04-07', 35, 15),
('2026-04-08', 36, 16),
('2026-04-08', 37, 17),
('2026-04-08', 38, 18),
('2026-04-08', 39, 19),
('2026-04-08', 40, 20),
('2026-04-09', 41, 1),
('2026-04-09', 42, 2),
('2026-04-09', 43, 3),
('2026-04-09', 44, 4),
('2026-04-09', 45, 5),
('2026-04-10', 46, 6),
('2026-04-10', 47, 7),
('2026-04-10', 48, 8),
('2026-04-10', 49, 9),
('2026-04-10', 50, 10),
('2026-04-11', 51, 11),
('2026-04-11', 52, 12),
('2026-04-11', 53, 13),
('2026-04-11', 54, 14),
('2026-04-11', 55, 15);

-- ESTIMATION (55 entrées)
INSERT INTO estimation (montant_est, statut_est, date_est, id_prod, id_exp) VALUES
(1050, 'acceptee', '2026-04-02', 1, 41),
(140, 'acceptee', '2026-04-02', 2, 42),
(750, 'acceptee', '2026-04-02', 3, 43),
(380, 'acceptee', '2026-04-02', 4, 44),
(280, 'acceptee', '2026-04-02', 5, 45),
(110, 'acceptee', '2026-04-03', 6, 46),
(70, 'acceptee', '2026-04-03', 7, 47),
(180, 'acceptee', '2026-04-03', 8, 48),
(35, 'acceptee', '2026-04-03', 9, 49),
(850, 'acceptee', '2026-04-03', 10, 50),
(650, 'acceptee', '2026-04-04', 11, 51),
(460, 'acceptee', '2026-04-04', 12, 52),
(160, 'acceptee', '2026-04-04', 13, 53),
(80, 'acceptee', '2026-04-04', 14, 54),
(130, 'acceptee', '2026-04-04', 15, 55),
(920, 'acceptee', '2026-04-05', 16, 41),
(220, 'acceptee', '2026-04-05', 17, 42),
(980, 'acceptee', '2026-04-05', 18, 43),
(540, 'acceptee', '2026-04-05', 19, 44),
(60, 'acceptee', '2026-04-05', 20, 45),
(170, 'acceptee', '2026-04-06', 21, 46),
(150, 'acceptee', '2026-04-06', 22, 47),
(120, 'acceptee', '2026-04-06', 23, 48),
(170, 'acceptee', '2026-04-06', 24, 49),
(820, 'acceptee', '2026-04-06', 25, 50),
(360, 'acceptee', '2026-04-07', 26, 51),
(230, 'acceptee', '2026-04-07', 27, 52),
(135, 'acceptee', '2026-04-07', 28, 53),
(110, 'acceptee', '2026-04-07', 29, 54),
(90, 'acceptee', '2026-04-07', 30, 55),
(470, 'acceptee', '2026-04-08', 31, 41),
(320, 'acceptee', '2026-04-08', 32, 42),
(560, 'acceptee', '2026-04-08', 33, 43),
(100, 'acceptee', '2026-04-08', 34, 44),
(50, 'acceptee', '2026-04-08', 35, 45),
(400, 'acceptee', '2026-04-09', 36, 46),
(180, 'acceptee', '2026-04-09', 37, 47),
(260, 'acceptee', '2026-04-09', 38, 48),
(730, 'acceptee', '2026-04-09', 39, 49),
(680, 'acceptee', '2026-04-09', 40, 50),
(820, 'acceptee', '2026-04-10', 41, 51),
(35, 'refusee', '2026-04-10', 42, 52),
(75, 'en_attente', '2026-04-10', 43, 53),
(45, 'refusee', '2026-04-10', 44, 54),
(270, 'acceptee', '2026-04-10', 45, 55),
(460, 'acceptee', '2026-04-11', 46, 41),
(1100, 'acceptee', '2026-04-11', 47, 42),
(650, 'acceptee', '2026-04-11', 48, 43),
(120, 'acceptee', '2026-04-11', 49, 44),
(70, 'acceptee', '2026-04-11', 50, 45),
(180, 'acceptee', '2026-04-12', 51, 46),
(130, 'acceptee', '2026-04-12', 52, 47),
(210, 'acceptee', '2026-04-12', 53, 48),
(620, 'acceptee', '2026-04-12', 54, 49),
(30, 'acceptee', '2026-04-12', 55, 50);

-- OFFRE
INSERT INTO offre (montant, statut, date_off, id_prod, id_ach) VALUES

-- Produit 1 (estimation 1050)
(1000, 'refusee', '2026-04-03', 1, 21),
(1100, 'conclue', '2026-04-04', 1, 22),

-- Produit 2 (estimation 140)
(130, 'refusee', '2026-04-03', 2, 23),
(150, 'conclue', '2026-04-04', 2, 24),

-- Produit 3 (estimation 750)
(700, 'refusee', '2026-04-03', 3, 25),
(820, 'conclue', '2026-04-04', 3, 26),

-- Produit 4 (estimation 380)
(350, 'refusee', '2026-04-03', 4, 27),
(420, 'conclue', '2026-04-04', 4, 28),

-- Produit 5 (estimation 280)
(250, 'refusee', '2026-04-03', 5, 29),
(300, 'conclue', '2026-04-04', 5, 30),

-- Produit 6 (estimation 110)
(90, 'refusee', '2026-04-04', 6, 31),
(120, 'conclue', '2026-04-05', 6, 32),

-- Produit 7 (estimation 70)
(60, 'refusee', '2026-04-04', 7, 33),
(85, 'conclue', '2026-04-05', 7, 34),

-- Produit 8 (estimation 180)
(150, 'refusee', '2026-04-04', 8, 35),
(210, 'conclue', '2026-04-05', 8, 36),

-- Produit 9 (estimation 35)
(25, 'refusee', '2026-04-04', 9, 37),
(40, 'conclue', '2026-04-05', 9, 38),

-- Produit 10 (estimation 850)
(800, 'refusee', '2026-04-05', 10, 39),
(950, 'conclue', '2026-04-06', 10, 40),

-- Produits 11–20
(600, 'refusee', '2026-04-05', 11, 21),
(720, 'conclue', '2026-04-06', 11, 22),
(450, 'refusee', '2026-04-05', 12, 23),
(500, 'conclue', '2026-04-06', 12, 24),
(150, 'refusee', '2026-04-05', 13, 25),
(190, 'conclue', '2026-04-06', 13, 26),
(70, 'refusee', '2026-04-05', 14, 27),
(95, 'conclue', '2026-04-06', 14, 28),
(120, 'refusee', '2026-04-05', 15, 29),
(160, 'conclue', '2026-04-06', 15, 30),

(900, 'refusee', '2026-04-06', 16, 31),
(1050, 'conclue', '2026-04-07', 16, 32),
(200, 'refusee', '2026-04-06', 17, 33),
(260, 'conclue', '2026-04-07', 17, 34),
(900, 'refusee', '2026-04-06', 18, 35),
(1150, 'conclue', '2026-04-07', 18, 36),
(500, 'refusee', '2026-04-06', 19, 37),
(650, 'conclue', '2026-04-07', 19, 38),
(50, 'refusee', '2026-04-06', 20, 39),
(75, 'conclue', '2026-04-07', 20, 40),

-- Produits 21–30
(150, 'refusee', '2026-04-07', 21, 21),
(210, 'conclue', '2026-04-08', 21, 22),
(140, 'refusee', '2026-04-07', 22, 23),
(180, 'conclue', '2026-04-08', 22, 24),
(110, 'refusee', '2026-04-07', 23, 25),
(140, 'conclue', '2026-04-08', 23, 26),

(160, 'refusee', '2026-04-07', 24, 27),
(200, 'conclue', '2026-04-08', 24, 28),
(780, 'refusee', '2026-04-07', 25, 29),
(920, 'conclue', '2026-04-08', 25, 30),

(300, 'refusee', '2026-04-08', 26, 31),
(420, 'conclue', '2026-04-09', 26, 32),
(200, 'refusee', '2026-04-08', 27, 33),
(270, 'conclue', '2026-04-09', 27, 34),
(120, 'refusee', '2026-04-08', 28, 35),
(160, 'conclue', '2026-04-09', 28, 36),

(100, 'refusee', '2026-04-08', 29, 37),
(130, 'conclue', '2026-04-09', 29, 38),
(80, 'refusee', '2026-04-08', 30, 39),
(110, 'conclue', '2026-04-09', 30, 40),

-- Produits 31–40
(450, 'refusee', '2026-04-09', 31, 21),
(550, 'conclue', '2026-04-10', 31, 22),
(300, 'refusee', '2026-04-09', 32, 23),
(370, 'conclue', '2026-04-10', 32, 24),
(500, 'refusee', '2026-04-09', 33, 25),
(650, 'conclue', '2026-04-10', 33, 26),

(90, 'refusee', '2026-04-09', 34, 27),
(130, 'conclue', '2026-04-10', 34, 28),
(40, 'refusee', '2026-04-09', 35, 29),
(70, 'conclue', '2026-04-10', 35, 30),

(350, 'refusee', '2026-04-10', 36, 31),
(480, 'conclue', '2026-04-11', 36, 32),
(150, 'refusee', '2026-04-10', 37, 33),
(220, 'conclue', '2026-04-11', 37, 34),
(200, 'refusee', '2026-04-10', 38, 35),
(310, 'conclue', '2026-04-11', 38, 36),

(700, 'refusee', '2026-04-10', 39, 37),
(850, 'conclue', '2026-04-11', 39, 38),
(650, 'refusee', '2026-04-10', 40, 39),
(800, 'conclue', '2026-04-11', 40, 40);

-- =========================================
-- AJOUT PRODUIT TEST AVEC ESTIMATION EN ATTENTE POUR ALICE (ANNONCEUR 1)
-- =========================================

-- Nouveau produit
INSERT INTO produit (spec, nom, prix_souhaite)
VALUES ('Produit test Alice', 'Test Alice', 500);

-- Associer à une catégorie (ex: Electronique = id 1)
INSERT INTO appartient_a (id_prod, id_cat)
VALUES (56, 1);

-- Affichage par Alice (id_util = 1)
INSERT INTO affiche (date_aff, id_prod, id_ann)
VALUES ('2026-04-15', 56, 1);

-- Estimation en attente par un expert (ex: expert 41)
INSERT INTO estimation (montant_est, statut_est, date_est, id_prod, id_exp)
VALUES (480, 'en_attente', '2026-04-15', 56, 41);

-- =========================================
-- PRODUITS SANS ESTIMATION (POUR TEST EXPERT)
-- =========================================

-- Produits 57–60
INSERT INTO produit (spec, nom, prix_souhaite) VALUES
('Produit sans estimation 1', 'NoEst1', 300),
('Produit sans estimation 2', 'NoEst2', 450),
('Produit sans estimation 3', 'NoEst3', 200),
('Produit sans estimation 4', 'NoEst4', 600);

-- Catégories (ex: Electronique)
INSERT INTO appartient_a (id_prod, id_cat) VALUES
(57, 1),
(58, 1),
(59, 1),
(60, 1);

-- Affichage (par différents annonceurs)
INSERT INTO affiche (date_aff, id_prod, id_ann) VALUES
('2026-04-15', 57, 1),
('2026-04-15', 58, 2),
('2026-04-15', 59, 3),
('2026-04-15', 60, 4);