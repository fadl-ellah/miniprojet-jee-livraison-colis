# LivraisonColis

Application JEE de gestion de livraison de colis (Servlets, JSP, JDBC, MySQL 8, Tomcat 10.0, JDK 17).

## Prérequis
- JDK 17, Tomcat 10.0, MySQL 8, Eclipse (Java EE)
- Copier `mysql-connector-j-8.x.jar` dans le dossier `lib` de Tomcat

## Base de données
1. Exécuter `sql/schema.sql` avec le compte root.
2. Exécuter `sql/data.sql`.
3. Vérifier `META-INF/context.xml` (compte `livraison_app`).

## Déploiement
Lancer sur Tomcat puis ouvrir http://localhost:8080/LivraisonColis/

## Comptes de test
| Rôle    | Utilisateur | Mot de passe |
|---------|-------------|--------------|
| ADMIN   | admin       | admin123     |
| EMPLOYE | employe     | employe123   |