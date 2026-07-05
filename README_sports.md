# ⚽ Sports Data Platform

## Présentation

Sports Data Platform est un projet combinant traitement de données et développement backend : un pipeline
Python récupère et stocke des données d'équipes de football, et une API REST Java/Spring Boot expose ces
données de manière sécurisée. L'objectif était de construire un projet cohérent démontrant à la fois des
compétences en manipulation de données (Python) et en développement d'API robustes (Java).

## Architecture

```
sports-data-pipeline/
├── src/
│   ├── test_api.py         # Script de test de connexion à l'API externe
│   └── database.py         # Récupération des données et sauvegarde en PostgreSQL
├── venv/
└── sports-data-api/        # API REST Java/Spring Boot
    ├── src/main/java/com/tchikpo/sports_data_api/
    │   ├── model/Equipe.java
    │   ├── repository/EquipeRepository.java
    │   └── controller/EquipeController.java
    └── pom.xml
```

## Fonctionnalités

- Récupération de données d'équipes de football via l'API TheSportsDB
- Stockage structuré dans une base de données PostgreSQL (Pandas + SQLAlchemy)
- API REST Java exposant les données au format JSON (endpoint `/equipes`)
- Accès à l'API protégé par authentification (Spring Security)

## Installation

### Partie Python (pipeline de données)

```bash
cd sports-data-pipeline
python -m venv venv
venv\Scripts\activate
pip install requests pandas sqlalchemy psycopg2-binary
python src/database.py
```

### Partie Java (API REST)

```bash
cd sports-data-api
./mvnw spring-boot:run
```

Accéder à l'API : `http://localhost:8080/equipes`
Identifiants par défaut définis dans `application.properties`.

## Technologies utilisées

Python, Pandas, PostgreSQL, Java, Spring Boot, Spring Data JPA, Spring Security, Maven

## Points techniques notables

Le principal défi technique de ce projet a été la cohabitation entre deux écosystèmes différents autour
de la même base de données : Pandas (Python) a créé les tables PostgreSQL en conservant la casse exacte
des noms de colonnes provenant de l'API externe (ex. `idTeam`, `strTeam`), alors qu'Hibernate (côté Java)
applique par défaut une conversion automatique vers le snake_case (`id_team`). Cette différence provoquait
une erreur `column does not exist` au moment de la lecture des données depuis l'API Java.

La résolution a consisté à forcer explicitement, dans l'entité JPA, le nom exact des colonnes attendues
via `@Column(name = "\"idTeam\"")`, en conservant les guillemets doubles pour indiquer à PostgreSQL de
respecter la casse d'origine plutôt que de la convertir automatiquement en minuscules.

## Pistes d'amélioration

- Authentification par token JWT plutôt que login basique
- Ajout des matchs et statistiques en plus des équipes
- Mise à jour automatisée des données (tâche planifiée)
- Tests automatisés sur la couche Python et Java
