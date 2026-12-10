# R304 Projet Simulation – Village du Père Noël
 
[![CI](https://github.com/JimmyLefebvre/R304-Projet-Simulation/actions/workflows/ci.yml/badge.svg)](https://github.com/JimmyLefebvre/R304-Projet-Simulation/actions/workflows/ci.yml)
[![pipeline](https://gitlab.com/JimmyLefebvre/R304-Projet-Simulation/badges/main/pipeline.svg)](https://gitlab.com/JimmyLefebvre/R304-Projet-Simulation/-/pipelines)
[![coverage](https://gitlab.com/JimmyLefebvre/R304-Projet-Simulation/badges/main/coverage.svg)](https://gitlab.com/JimmyLefebvre/R304-Projet-Simulation/-/pipelines)
 
Simulation en ligne de commande du village du Père Noël (TD3)
réalisée pour la ressource R3.04 Qualité de développement, BUT Informatique, IUT d'Aix-en-Provence.
 
**Auteurs** : BAYEUX Tristan, FOUGERON Lena, LEFEBVRE Jimmy
 
## Liens
 
- Dépôt : https://github.com/JimmyLefebvre/R304-Projet-Simulation
- Javadoc : https://jimmylefebvre.github.io/R304-Projet-Simulation/
- Pipeline GitLab : https://gitlab.com/JimmyLefebvre/R304-Projet-Simulation/-/pipelines
- Gestion de projet : [lien GitHub Projects / Issues à compléter]
 
## Prérequis
 
- JDK 25
- Maven 3.9 ou plus récent
 
## Démarrage rapide
 
```bash
git clone https://github.com/JimmyLefebvre/R304-Projet-Simulation.git
cd R304-Projet-Simulation
mvn clean verify     # compile, lance les tests, génère le rapport JaCoCo
mvn -q exec:java     # lance l'application (classe VillagePereNoel.simulation.Launcher)
```
 
Depuis Eclipse : *File > Import > Existing Maven Projects*, puis exécuter `Launcher`.
 
## Le jeu en bref
 
Vous êtes le Père Noël. Pendant 30 tours, des événements aléatoires frappent le village et vous disposez
de 3 actions par tour (examiner, faire entretenir un bâtiment, transférer un personnage).
Victoire si la magie de Noël moyenne atteint 76, défaite si elle tombe à 25.
Le détail est dans le manuel d'utilisation.
 
## Arborescence
 
```
src/main/java/VillagePereNoel/
├── simulation/   lanceur et interface Simulation
├── village/      village, tour de jeu, menu, Père Noël, rencontres funestes
├── buildings/    Building (abstraite) et bâtiments concrets
├── Characters/   Character (abstraite), registre, humanoids/, creatures/
├── exceptions/   exceptions métier
└── utils/        tri fusion générique, outils de hasard
src/test/java/    tests JUnit 5 (même arborescence)
```
 
## Tests et qualité
 
- `mvn clean verify` : tests JUnit 5 et rapport de couverture dans `target/site/jacoco/index.html`
- `mvn javadoc:javadoc` : Javadoc dans `target/site/apidocs/`
- CI : GitHub Actions (`mvn verify javadoc:javadoc`), puis miroir vers GitLab qui publie les artefacts JaCoCo
 
## Workflow Git
 
- Une issue par tâche, un milestone par livrable.
- Branches : `type/numéro-slug` (ex. `feature/4-calculator`).
- Commits : `type(scope): message (#n)`.
- Pull Request vers `main`, qui est protégée.
 
## Documents du rendu
 
- Spécification fonctionnelle technique (étude de conception et clôture du travail)
- Manuel d'utilisation
- `SOURCES.md` : sources utilisées et historique des prompts IA (`promptsIA.md`)
