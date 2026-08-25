# Spring MVC JSP - Gestion des Ressources

## 📋 Description
Application web Spring MVC multi-modules pour la gestion des ressources avec interface JSP et base de données MySQL.

## 🏗️ Architecture Multi-modules
- **ihm** : Interface utilisateur (Web - JSP)
- **common** : Entités communes
- **metier** : Services métier et logique applicative
- **repository** : Couche d'accès aux données
- **webservices** : Services REST API
- **api** : Interfaces communes

## 🛠️ Technologies Utilisées
- **Spring Framework 5.2.22** (pas Spring Boot)
- **Spring MVC** pour l'architecture web
- **JPA/Hibernate** pour la persistance
- **JSP + JSTL** pour les vues
- **Bootstrap 5** pour l'interface utilisateur
- **MySQL 8** pour la base de données
- **Maven** pour la gestion des dépendances
- **Jetty** comme serveur d'application

## 🎯 Fonctionnalités
- ✅ CRUD complet pour les ressources
- ✅ Interface responsive avec Bootstrap
- ✅ Validation des formulaires
- ✅ Gestion des états (Actif/Inactif)
- ✅ Architecture modulaire Maven
- ✅ Configuration XML Spring

## 📊 Entité Ressource
```java
- id (String) - Identifiant unique
- nom (String) - Nom de la ressource
- nature (String) - Nature (Matériel, Logiciel, Humain, etc.)
- etat (Boolean) - État actif/inactif
```

## 🚀 Installation et Lancement

### Prérequis
- Java 11+
- Maven 3.6+
- MySQL 8.0+
- IDE (IntelliJ IDEA recommandé)

### Configuration Base de Données
1. Créer une base de données MySQL :
```sql
CREATE DATABASE springmvc_ressources;
```

2. Configurer les paramètres dans `ihm/src/main/resources/application.properties`

### Lancement
```bash
# Compilation de tous les modules
mvn clean install

# Lancement avec Jetty
cd ihm
mvn jetty:run
```

### Accès à l'application
- **URL principale** : http://localhost:8080/ihm/
- **Gestion des ressources** : http://localhost:8080/ihm/ressources

## 📁 Structure du Projet
```
springmvc-jsp-exam/
├── pom.xml (Parent)
├── common/          # Entités JPA
├── metier/          # Services métier
├── repository/      # Repositories
├── ihm/            # Interface web (JSP)
├── webservices/    # API REST
├── api/            # Interfaces
└── README.md
```

## 🎨 Interface Utilisateur
- Interface moderne avec Bootstrap 5
- Navigation intuitive
- Messages de notification
- Formulaires de validation
- Actions CRUD avec confirmations

## 🔧 Configuration
- **Spring XML** (pas d'annotations Java Config)
- **DispatcherServlet** configuré dans web.xml
- **EntityManager** JPA avec Hibernate
- **Transactions** déclaratives

## 👥 Auteur
**Amadou Mapathe BEYE**

## 📄 Licence
Ce projet est sous licence MIT.