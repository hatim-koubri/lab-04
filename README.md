# TP 4 — Hibernate et persistance des données

Projet Maven Java 11 avec Hibernate 5.6, MySQL, JUnit 5, entités `Salle` et `Machine`, association One-to-Many/Many-to-One, DAO générique, services, transactions et recherche HQL par marque.

## Préparer MySQL

Créez la base avant le premier lancement :

```sql
CREATE DATABASE db_tp_hibernate CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

La configuration par défaut attend `localhost:3306`, utilisateur `root` et mot de passe vide. Vous pouvez remplacer ces valeurs sans modifier le fichier XML, grâce aux propriétés Java :

```powershell
$env:MAVEN_OPTS='-Dhibernate.connection.url=jdbc:mysql://localhost:3306/db_tp_hibernate?useSSL=false&serverTimezone=UTC -Dhibernate.connection.username=root -Dhibernate.connection.password=votre_mot_de_passe'
```

Sans propriétés personnalisées, Hibernate utilise `root` avec un mot de passe vide.

## Compiler, tester et exécuter

```powershell
mvn clean test
mvn exec:java -Dexec.mainClass=test.MainTest
```

Pour lancer `MainTest` depuis l'IDE, exécutez sa méthode `main`. Hibernate crée ou met à jour les tables via `hbm2ddl.auto=update`. Une connexion MySQL active et la base précréée sont nécessaires. Les tests JUnit de `SalleService` utilisent un DAO simulé et ne nécessitent pas MySQL.

> Chaque lancement de `MainTest` ajoute une nouvelle salle et une machine d'exemple.
