# R304 Projet Simulation

[![CI](https://github.com/JimmyLefebvre/R304-Projet-Simulation/actions/workflows/ci.yml/badge.svg)](https://github.com/JimmyLefebvre/R304-Projet-Simulation/actions/workflows/ci.yml)
[![pipeline](https://gitlab.com/JimmyLefebvre/R304-Projet-Simulation/badges/main/pipeline.svg)](https://gitlab.com/JimmyLefebvre/R304-Projet-Simulation/-/pipelines)
[![coverage](https://gitlab.com/JimmyLefebvre/R304-Projet-Simulation/badges/main/coverage.svg)](https://gitlab.com/JimmyLefebvre/R304-Projet-Simulation/-/pipelines)

- Javadoc : https://jimmylefebvre.github.io/R304-Projet-Simulation/
- Tableau de projet : LIEN_VERS_LE_PROJECT
- Pipeline GitLab : https://gitlab.com/JimmyLefebvre/R304-Projet-Simulation/-/pipelines

## Workflow
- Une issue par tâche, un milestone par livrable.
- Branches : `type/numéro-slug` (ex. `feature/4-calculator`).
- Commits : `type(scope): message (#n)`.
- PR vers `main` avec `Closes #n`, squash merge. `main` est protégée.

## CI
GitHub Actions (`mvn verify`, Javadoc) puis miroir vers GitLab, dont le pipeline (`.gitlab-ci.yml`) publie les artefacts JaCoCo.

## Lancer les tests
`mvn clean verify` ; rapport : `target/site/jacoco/index.html`.