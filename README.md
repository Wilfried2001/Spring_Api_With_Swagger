# 🚀 Spring Boot REST API — Documentation Swagger

![Java](https://img.shields.io/badge/Java-17+-red?logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?logo=springboot)
![Maven](https://img.shields.io/badge/Maven-Build-blue?logo=apachemaven)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI%203-yellow?logo=swagger)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

---

## 📌 Description

Ce projet est une **API REST** construite avec **Spring Boot** et documentée automatiquement via **Swagger / OpenAPI 3**.  
Il fournit une architecture claire, modulaire et facilement extensible.

---

## ✨ Fonctionnalités

- 🔹 Architecture REST propre (Controller → Service → Repository)  
- 🔹 Documentation interactive Swagger UI  
- 🔹 Gestion globale des erreurs (`@ControllerAdvice`)  
- 🔹 Spring Data JPA + Hibernate  
- 🔹 Configuration prête pour Dev / Prod  
- 🔹 Code scalable et maintenable

---

## 🛠️ Stack technique

| Technologie | Version |
|------------|---------|
| Java       | 17+     |
| Spring Boot | 3.x |
| Maven | — |
| JPA / Hibernate | — |
| Swagger / OpenAPI | 3.x |

---

## 📁 Structure du projet

```
src/
 └── main/
     ├── java/
     │   └── com.example.api
     │        ├── controller
     │        ├── service
     │        ├── repository
     │        ├── entity
     │        └── exception
     └── resources/
         ├── application.properties
         └── data.sql
```

---

## 📚 Documentation Swagger

### ➕ Dépendance Maven

```xml
<dependency>
  <groupId>org.springdoc</groupId>
  <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
  <version>2.3.0</version>
</dependency>
```

### 🔗 Accès Swagger

| URL | Description |
|-----|-------------|
| http://localhost:8080/swagger-ui/index.html | Interface Swagger |
| http://localhost:8080/v3/api-docs | Documentation JSON |

---

## ▶️ Installation & Exécution

### 1️⃣ Cloner le projet

```bash
git clone https://github.com/username/nom-du-projet.git
cd nom-du-projet
```

### 2️⃣ Installer les dépendances

```bash
mvn clean install
```

### 3️⃣ Démarrer l’application

```bash
mvn spring-boot:run
```

➡️ API disponible : **http://localhost:8080**

---

## 🧪 Exemple d’endpoint

### GET `/api/v1/products`

```json
[
  {
    "id": 1,
    "name": "Produit A",
    "price": 15000,
    "quantity": 10
  }
]
```

---

## ❗ Gestion des erreurs

Exemple d’erreur standardisée :

```json
{
  "timestamp": "2025-01-01T12:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Ressource non trouvée",
  "path": "/api/v1/products/99"
}
```

---

## 🔧 Build pour la production

```bash
mvn clean package
```

JAR généré :

```
target/nom-du-projet.jar
```

---

## 🤝 Contribution

Les PR sont les bienvenues !  
Merci de respecter les conventions du projet.

---

## 📄 Licence

Ce projet est distribué sous la licence **MIT**.  
Consultez `LICENSE` pour plus d’informations.
