# 🎓 Application de Gestion Académique

Application Spring Boot complète pour la gestion d'une institution d'enseignement.

## ⚙️ Prérequis

- Java 17+
- Maven 3.8+
- MySQL 8.0+

## 🚀 Démarrage rapide

### 1. Préparer la base de données MySQL
La base de données `academic_db` sera créée automatiquement au premier démarrage
grâce au paramètre `createDatabaseIfNotExist=true` dans `application.properties`.

Vérifiez simplement que MySQL tourne et que l'utilisateur `root` / `ritchyboss13` est correct.

### 2. Lancer l'application
```bash
cd academic-management
mvn spring-boot:run
```
Ou avec le JAR :
```bash
mvn clean package -DskipTests
java -jar target/academic-management-1.0.0.jar
```

### 3. Accéder à l'application
Ouvrez : **http://localhost:8080**

## 👤 Comptes de démonstration (créés automatiquement)

| Rôle       | Username     | Mot de passe |
|------------|--------------|--------------|
| ADMIN      | admin        | admin123     |
| PROFESSEUR | prof.dupont  | prof123      |
| ETUDIANT   | etu.martin   | etu123       |

## 📁 Structure du projet

```
src/main/java/com/academic/
├── AcademicApplication.java        # Point d'entrée
├── config/                         # Sécurité, ModelMapper, DataInitializer
├── controller/                     # AdminController, ProfesseurController, EtudiantController
├── dto/                            # Objets de transfert de données
├── entity/                         # Entités JPA (User, Admin, Professeur, Etudiant, Matiere, Note)
├── exception/                      # Gestion globale des erreurs
├── repository/                     # Interfaces Spring Data JPA
└── service/                        # Logique métier

src/main/resources/
├── application.properties          # Config MySQL, JPA, serveur
├── static/css/style.css            # Styles CSS
└── templates/                      # Templates Thymeleaf
    ├── auth/login.html
    ├── admin/                      # Dashboard, CRUD Professeurs/Etudiants/Matieres
    ├── professeur/                 # Dashboard, Notes, Moyennes
    └── etudiant/                   # Dashboard, Notes, Bulletin Semestriel
```

## 🔒 Sécurité
- Mots de passe chiffrés avec **BCrypt**
- Sessions Spring Security avec protection **CSRF**
- Accès par rôle : ADMIN / PROFESSEUR / ETUDIANT
- Redirection automatique vers le bon dashboard selon le rôle

## 📊 Fonctionnalités
- **ADMIN** : CRUD complet Professeurs, Étudiants, Matières + assignation
- **PROFESSEUR** : Gestion des notes, calcul des moyennes, classement
- **ÉTUDIANT** : Consultation notes, moyenne générale, bulletin semestriel imprimable
