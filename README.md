# LivraisonColis

Application web de gestion de livraison de colis, réalisée en **JEE** (Servlets, JSP, JDBC) selon l'architecture **MVC** en couches, sans aucun framework.

Mini-projet du module *JEE et Architecture MVC* : DUT Génie Informatique, option Réseaux (ILR), EST Khénifra, encadré par **Pr. Mouhcine Slimani**.

## Équipe

| Membre | GitHub |
|--------|--------|
| [Nom Prénom 1] | [@fadl-ellah](https://github.com/fadl-ellah) |
| [Nom Prénom 2] | [@pseudo-github] |

## Présentation

Une petite entreprise de livraison gère ses **livreurs**, ses **tournées** et ses **colis**. L'administrateur enregistre les livreurs, crée les tournées et affecte les colis aux tournées. L'employé consulte les colis et marque leur livraison.

### Fonctionnalités

- Authentification (connexion / déconnexion) avec deux rôles : `ADMIN` et `EMPLOYE`
- CRUD sur trois entités : **Colis**, **Tournées**, **Livreurs**
- Relations un-à-plusieurs : un livreur a plusieurs tournées, une tournée contient plusieurs colis
- Recherche textuelle (numéro de suivi, expéditeur, destinataire) et filtre par statut de livraison
- Affectation d'un colis à une tournée depuis une liste déroulante limitée à la ville de la tournée
- Tableau de bord : total, livrés, en cours, en attente, tournées du jour, 5 derniers colis
- Validation des formulaires avec réaffichage des valeurs saisies et messages d'erreur
- Confirmation avant suppression et messages de succès
- Pages d'erreur personnalisées (403, 404, 500)

### Règles métier

1. Une tournée contient au maximum **10 colis**.
2. Un colis **livré** ne peut plus être modifié, déplacé ni supprimé.

Règles de cohérence associées :

- Un colis n'est livrable que s'il est affecté à une tournée.
- La ville d'un colis affecté à une tournée ne change plus.
- La ville d'une tournée contenant des colis ne change plus.
- Une tournée contenant un colis livré ne peut pas être supprimée.
- Un livreur qui a des tournées ne peut pas être supprimé.
- La suppression d'une tournée (sans colis livré) libère ses colis dans une transaction.

### Statut d'un colis

Le statut est déduit, jamais stocké :

| Condition | Statut |
|-----------|--------|
| `livre = TRUE` | Livré |
| `livre = FALSE` et affecté à une tournée | En cours de livraison |
| `livre = FALSE` et sans tournée | En attente |

### Droits par rôle

| Rôle | Accès |
|------|-------|
| `ADMIN` | Tout : tableau de bord, colis, tournées, livreurs |
| `EMPLOYE` | Liste des colis (recherche, filtre) et bouton « Livrer » uniquement |

Les droits sont vérifiés côté serveur par `SecuriteFiltre`, pas seulement en masquant les boutons.

## Technologies

| Élément | Version |
|---------|---------|
| Java | JDK 17 |
| Serveur | Apache Tomcat 10.0 (Servlet 5.0, JSP 3.0, `jakarta.*`) |
| Base de données | MySQL 8 |
| Accès aux données | JDBC pur, `PreparedStatement`, `DataSource` via JNDI (pool Tomcat) |
| Vues | JSP + EL + scriptlets limités à `for` et `if` (sans JSTL) |
| Interface | Bootstrap 5 |
| IDE | Eclipse IDE for Enterprise Java and Web Developers |

Aucun framework (Spring, Hibernate, JSF, Struts…) n'est utilisé.

## Architecture

```
Navigateur
   │  GET / POST /app/...
   ▼
SecuriteFiltre      authentification et contrôle du rôle
   ▼
FrontServlet        un seul contrôleur : "MÉTHODE /chemin" → Commande
   ▼
Commande            lit la requête, appelle le service, choisit la vue
   ▼
Service             validation, règles métier, connexion et transactions
   ▼
Dao                 requêtes SQL uniquement
   ▼
MySQL               pool de connexions jdbc/livraison
```

- Toutes les couches reposent sur des **interfaces** ; la seule classe qui instancie et relie les objets est `Demarrage` (`@WebListener`).
- Le **Front Controller** `FrontServlet` délègue à une classe `Commande` par action.
- Le Dao reçoit une `Connection` et lève `SQLException` ; le service ouvre la connexion, gère la transaction et traduit les erreurs (`TraductionSql`).
- Les JSP sont placées sous `WEB-INF/vues` et n'ont ni SQL ni règle métier.
- Après chaque formulaire réussi : **Post / Redirect / Get**.
- Les mots de passe sont stockés sous forme de hash `SHA2` salé, calculé par MySQL.

### Structure du projet

```
miniprojet-jee-livraison-colis/
├── sql/
│   ├── schema.sql
│   └── data.sql
└── src/main/
    ├── java/ma/estk/livraison/
    │   ├── config/        Demarrage
    │   ├── domain/        entités, enums, exceptions
    │   ├── dao/           interfaces
    │   │   └── impl/      implémentations JDBC
    │   ├── service/       interfaces
    │   │   └── impl/      implémentations, TraductionSql
    │   └── web/
    │       ├── commande/  une classe par action
    │       ├── dto/       formulaires, vues, Mappers
    │       └── vue/       Html (échappement)
    └── webapp/
        ├── META-INF/context.xml
        ├── WEB-INF/web.xml
        ├── WEB-INF/vues/  pages JSP et fragments
        ├── css/
        └── index.html
```

## Installation

### Prérequis

- JDK 17
- Apache Tomcat 10.0.x
- MySQL 8
- Eclipse IDE for Enterprise Java and Web Developers
- Pilote **MySQL Connector/J 8.x** (`mysql-connector-j-8.x.x.jar`)

### 1. Créer la base de données

Exécuter les deux scripts avec le compte `root`, dans cet ordre :

```bash
mysql -u root -p < sql/schema.sql
mysql -u root -p < sql/data.sql
```

`schema.sql` crée la base `livraison`, le compte applicatif `livraison_app` et les tables. `data.sql` insère des données de test : 11 livreurs, 10 tournées, 30 colis et 2 comptes.

### 2. Installer le pilote MySQL

Copier `mysql-connector-j-8.x.x.jar` dans le dossier **`lib` de Tomcat** (`<TOMCAT_HOME>/lib`), et non dans le projet. Redémarrer Tomcat ensuite.

### 3. Vérifier la configuration

Le fichier `src/main/webapp/META-INF/context.xml` déclare la `DataSource` `jdbc/livraison`. Les valeurs par défaut (`livraison_app` / `mot_de_passe_exemple`) correspondent à `schema.sql`. Elles servent d'exemple local : à changer pour tout autre usage.

### 4. Lancer l'application

**Avec Eclipse :**

1. Importer ou créer un *Dynamic Web Project* nommé `LivraisonColis` (Target runtime : Tomcat 10.0, Dynamic web module 5.0).
2. Clic droit sur le projet, puis **Run As > Run on Server**.
3. Ouvrir <http://localhost:8080/LivraisonColis/>

**Avec un WAR :**

1. Eclipse : clic droit sur le projet, **Export > WAR file**.
2. Copier le `.war` dans `<TOMCAT_HOME>/webapps/` et démarrer Tomcat.
3. Ouvrir <http://localhost:8080/LivraisonColis/>

## Comptes de démonstration

| Rôle | Nom d'utilisateur | Mot de passe |
|------|-------------------|--------------|
| Administrateur | `admin` | `admin123` |
| Employé | `employe` | `employe123` |

Ces comptes sont fictifs et réservés au test local.

## Routes principales

| Méthode | Chemin | Rôle |
|---------|--------|------|
| GET / POST | `/app/connexion` | Public |
| POST | `/app/deconnexion` | Connecté |
| GET | `/app/tableau-bord` | ADMIN |
| GET / POST | `/app/colis` | GET : tous ; POST : ADMIN |
| POST | `/app/colis/livrer` | ADMIN, EMPLOYE |
| POST | `/app/colis/supprimer` | ADMIN |
| GET / POST | `/app/livreurs`, `/app/tournees` | ADMIN |
| POST | `/app/livreurs/supprimer`, `/app/tournees/supprimer` | ADMIN |
| GET | `/app/tournees/detail?id=` | ADMIN |
| POST | `/app/tournees/affecter` | ADMIN |

## Organisation Git

- `main` contient toujours une version qui fonctionne.
- Un fichier de travail par fonctionnalité sur une branche `feature/...`, intégrée par Pull Request relue par l'autre membre.
- Version finale étiquetée `v1.0`.

## Licence

Projet pédagogique réalisé dans le cadre du DUT ILR, EST Khénifra, 2026.
