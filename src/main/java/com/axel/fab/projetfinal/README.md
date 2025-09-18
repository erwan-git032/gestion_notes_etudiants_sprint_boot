## API REST - Gestion des Étudiants et Notes

## Description du Projet

Ce projet est une application web de gestion des notes d'étudiants, développée avec le framework *Spring Boot*. 
Il fournit une API RESTful robuste et sécurisée pour gérer les informations des étudiants, des matières et de leurs notes.
Elle a également une interface graphique faite en HTML, CSS et Javascript.

## Auteurs

- ATAYI Axel
- SETODJI Fabiola

## Technologies Utilisées

- *Backend* : Spring Boot 3
- *Base de Données* : MySQL
- *Outil de Build* : Maven
- *Persistance* : Spring Data JPA (avec Hibernate)


## Dépendances utilisées

- Spring Web
- Spring Data JPA
- MySQL Driver
- Validation

## Fonctionnalités Principales

- *Gestion des Étudiants* : Crud complet (Création, Lecture, Mise à jour, Suppression) pour les informations des étudiants (nom, prénom, numéro d'étudiant, etc.).
- *Gestion des Matières* : Crud complet pour les matières enseignées.
- *Gestion des Notes* : Crud complet pour l'attribution des notes, leur modification et leur suppression. Une note est liée à un étudiant et une matière spécifique.
- *Sécurité* : Intégration de Spring Security pour protéger les endpoints de l'API avec des mécanismes d'authentification et d'autorisation.
- *Validation des Données* : Utilisation de Spring Validation pour assurer l'intégrité des données entrées dans le système.
- *Base de Données* : Persistance des données dans une base de données MySQL via Spring Data JPA.

##  À savoir

-Vous devez d'abord cloner le dépot
-Ensuite vous devez configurer la base de données MYSQL, configurer le fichier application.properties de la façon suivante:
    * Créez une base de données MySQL.
    * Le fichier src/main/resources/application.properties est préconfiguré pour se connecter à une base de données locale nommée notes_etudiants avec l'utilisateur root. *Assurez-vous de créer cette base de données et de mettre à jour le mot de passe si le vôtre est différent.*
    * Paramètres de connexion par défaut :
      properties
      spring.datasource.url=jdbc:mysql://localhost:3306/notes_etudiants
      spring.datasource.username=root
      spring.datasource.password=My_SQL_123_

*Démarrer l'application :*
* Utilisez votre IDE (IntelliJ, Eclipse) pour lancer la classe principale


## Structure

- `Etudiant` : nom, prénom, matricule, classe
- `Note` : matière, valeur, étudiant associé

## Interface Utilisateur

Une interface graphique est accessible via l’URL suivante après avoir run l'API :  
-  **[http://localhost:8080/](http://localhost:8080/)**

## Routes de l'API (avec POSTMAN)

## Gestion des étudiants

- **GET** `/etudiants` → Lister tous les étudiants
- **GET** `/etudiants/{id}` → Obtenir un étudiant par ID
- **POST** `/etudiants` → Ajouter un nouvel étudiant
- **PUT** `/etudiants/{id}` → Modifier un étudiant
- **DELETE** `/etudiants/{id}` → Supprimer un étudiant


## Gestions des notes

- **GET** `/notes` → Lister toutes les notes
- **GET** `/notes/{id}` → Obtenir une note par ID
- **POST** `/notes` → Ajouter une note
- **PUT** `/notes/{id}` → Modifier une note
- **DELETE** `/notes/{id}` → Supprimer une note

## Exemple de requête POST (JSON)

### Ajouter un étudiant

```json
{
  "nom": "ATAYI",
  "prenom": "Axel",
  "matricule": "AT01"
}
```

### Ajouter une note

```json
{
  "matiere": "Maths",
  "valeur": 20,
  "etudiant": {"id": 1}
}
```

### Axel ATAYI
GitHub : [https://github.com/erwan-git032](https://github.com/erwan-git032)