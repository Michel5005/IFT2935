# Projet IFT2935 – Système de vente conditionnelle

### Prérequis
Le projet nécessite :
- Java (version 21 ou plus)
- Maven
- PostgreSQL

---

### Initialisation de la base de données

1. Créer une base de données PostgreSQL (exemple : `projet_ift2935`)

2. Exécuter le fichier `DDL.sql` pour créer les tables :

```bash
psql -U postgres -d projet_ift2935 -f DDL.sql
```

3. Exécuter le fichier `data.sql` pour insérer les données :

```bash
psql -U postgres -d projet_ift2935 -f data.sql
```

---

### Configuration

Configurer les informations de connexion dans le fichier `db.properties` :

```properties
db.url=jdbc:postgresql://localhost:5432/projet_ift2935
db.user=postgres
db.password=123
```

*(Ces valeurs correspondent à la configuration utilisée par défaut dans le projet.)*

---

### Compilation

```bash
mvn clean compile
```

---

### Exécution

```bash
mvn javafx:run
```

---

### Comptes de test

- annonceur : alice / pass1  
- acheteur : user21 / pass21  
- expert : user41 / pass41  