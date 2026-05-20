-- Requête 1 - Lister tous les produits affichés
-- Pour le GUI acheteur
SELECT p.id_prod, p.nom, p.spec, p.prix_souhaite, a.date_aff
FROM produit p
JOIN affiche a ON p.id_prod = a.id_prod
ORDER BY a.date_aff DESC;

-- Requête 2 - Lister toutes les offres pour un produit donné
-- Pour le GUI annonceur
SELECT o.id_offre, o.montant, o.statut, o.date_off
FROM offre o
WHERE o.id_prod = 1
ORDER BY o.date_off DESC;

-- Requête 3 - Lister les produits par catégorie
SELECT c.nom_cat, p.id_prod, p.nom, p.prix_souhaite
FROM categorie c
JOIN appartient_a ap ON c.id_cat = ap.id_cat
JOIN produit p ON ap.id_prod = p.id_prod
ORDER BY c.nom_cat, p.nom;

-- Requête 4 - Montrer toutes les estimations faites par un expert
SELECT est.id_exp, est.id_prod, est.montant_est, est.statut_est, est.date_est
FROM estimation est
JOIN expert e ON est.id_exp = e.id_util
ORDER BY est.date_est DESC;

-- Requête 5 - Moyenne des offres pour un produit donné
-- Exemple d'aggrégation
SELECT p.id_prod, p.nom, AVG(o.montant) AS moyenne_offres
FROM produit p
JOIN offre o ON p.id_prod = o.id_prod
GROUP BY p.id_prod, p.nom
ORDER BY moyenne_offres DESC;

-- Requête 6 - Lister les produits affichés par un annonceur spécifique ainsi
-- que les estimations associées
SELECT u.pseudo AS annonceur,
       p.nom AS produit,
       p.prix_souhaite,
       est.montant_est,
       est.statut_est,
       a.date_aff
FROM affiche a
JOIN produit p ON a.id_prod = p.id_prod
JOIN annonceur ann ON a.id_ann = ann.id_util
JOIN utilisateur u ON ann.id_util = u.id_util
JOIN estimation est ON p.id_prod = est.id_prod
WHERE est.statut_est = 'acceptee'
ORDER BY a.date_aff DESC;

-- Requête 7 - Lister toutes les offres avec le nom du produit et le pseudo
--de l'acheteur
SELECT o.id_offre,
       u.pseudo AS acheteur,
       p.nom AS produit,
       o.montant,
       o.statut,
       o.date_off
FROM offre o
JOIN acheteur ach ON o.id_ach = ach.id_util
JOIN utilisateur u ON ach.id_util = u.id_util
JOIN produit p ON o.id_prod = p.id_prod
ORDER BY o.date_off DESC;

-- Requête 8 - Produits, catégories, annonceur et date d'affichage
SELECT p.nom AS produit,
       c.nom_cat AS categorie,
       u.pseudo AS annonceur,
       a.date_aff
FROM produit p
JOIN appartient_a ap ON p.id_prod = ap.id_prod
JOIN categorie c ON ap.id_cat = c.id_cat
JOIN affiche a ON p.id_prod = a.id_prod
JOIN annonceur ann ON a.id_ann = ann.id_util
JOIN utilisateur u ON ann.id_util = u.id_util
ORDER BY c.nom_cat, p.nom;

-- Requête 9 - Acheteurs ayant fait des offres au moins autant que
-- l'estimation d'expert
SELECT u.pseudo AS acheteur,
       p.nom AS produit,
       o.montant AS offre,
       est.montant_est AS estimation
FROM offre o
JOIN acheteur ach ON o.id_ach = ach.id_util
JOIN utilisateur u ON ach.id_util = u.id_util
JOIN produit p ON o.id_prod = p.id_prod
JOIN estimation est ON p.id_prod = est.id_prod
WHERE est.statut_est = 'acceptee'
  AND o.montant >= est.montant_est
ORDER BY o.montant DESC;

-- Requête 10 - Nombre d'offres par produit ainsi que l'annonceur
SELECT p.id_prod,
       p.nom AS produit,
       u.pseudo AS annonceur,
       COUNT(o.id_offre) AS nb_offres,
       MAX(o.montant) AS meilleure_offre
FROM produit p
JOIN affiche a ON p.id_prod = a.id_prod
JOIN annonceur ann ON a.id_ann = ann.id_util
JOIN utilisateur u ON ann.id_util = u.id_util
LEFT JOIN offre o ON p.id_prod = o.id_prod
GROUP BY p.id_prod, p.nom, u.pseudo
ORDER BY nb_offres DESC, meilleure_offre DESC NULLS LAST;