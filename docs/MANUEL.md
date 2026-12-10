# Manuel d'utilisation – Simulation du village du Père Noël

R3.04 Qualité de développement – BUT Informatique, IUT d'Aix-en-Provence
Auteurs : BAYEUX Tristan, FOUGERON Lena, LEFEBVRE Jimmy

## Sommaire

1. [Prérequis](#1-prérequis)
2. [Installation et lancement](#2-installation-et-lancement)
3. [Règles du jeu](#3-règles-du-jeu)
4. [Menus](#4-menus)
5. [Scénarios pas à pas](#5-scénarios-pas-à-pas)
6. [Tests et rapports](#6-tests-et-rapports)
7. [Problèmes fréquents](#7-problèmes-fréquents)

## 1. Prérequis

- JDK 25 (Temurin conseillé)
- Maven 3.9 ou plus récent
- Un terminal (PowerShell, bash, ou le terminal d'Eclipse ou d'IntelliJ)

## 2. Installation et lancement

```bash
git clone https://github.com/JimmyLefebvre/R304-Projet-Simulation.git
cd R304-Projet-Simulation
mvn clean verify     # compile et lance les tests
mvn -q exec:java     # lance l'application
```

Depuis Eclipse : *File > Import > Existing Maven Projects*, puis clic droit sur
`VillagePereNoel.simulation.Launcher` > *Run As > Java Application*.

## 3. Règles du jeu

### 3.1 But du jeu

Vous incarnez le Père Noël. Votre mission : faire monter la **magie de Noël** du village
pour que la tournée puisse avoir lieu.

| Issue | Condition |
|---|---|
| **Victoire** | La magie de Noël moyenne des habitants atteint **76** |
| **Défaite** | La moyenne tombe à **25** ou moins |
| **Défaite** | Il n'y a plus aucun habitant dans le village |
| **Défaite** | Les **30 tours** sont écoulés sans victoire |

La moyenne est calculée à la fin de chaque tour : magie totale ÷ nombre d'habitants.

### 3.2 Les habitants

Chaque personnage a trois jauges, de 0 à 100 :

| Jauge | Au départ | Signification |
|---|---|---|
| Magie de Noël | 50 | C'est elle qui décide de la victoire |
| Énergie (fatigue) | 100 | 100 = reposé ; les activités la consomment |
| Satiété (faim) | 100 | 100 = rassasié ; elle baisse avec les événements |

Le village de départ compte 17 personnages :

| Famille | Personnages | Particularités |
|---|---|---|
| Enfants | Buddy, Pip, Hermey, Stella, Flora, Jingle, Lily | Gagnent **deux fois plus** de magie que les autres en jouant (+10 au lieu de +5) |
| Lutins | Tom (lutin), Sparkle (lutin farceur), Penny (lutine postière) | Travaillent à l'atelier (ou à la poste pour Penny) ; Sparkle fait des farces |
| Fée de Noël | Aurora | Travaille à l'atelier, pratique la magie à l'école ou à l'aire de jeux |
| Rennes | Rudolph, Comet, Vixen | Vivent dans leur enclos |
| Bonhomme de neige vivant | Frosty | **Fond** s'il reste 3 tours de suite dans un bâtiment fermé |
| Loups-garous | Fenrir, Luna | Partent **chasser** quand ils ont faim (voir 3.5) |

Les enfants, lutins et fées sont des **humanoïdes** ; les rennes, le bonhomme de neige et les
loups-garous sont des **créatures**. Lutins, fée et bonhomme de neige sont aussi des **êtres fantastiques**.

### 3.3 Les bâtiments

Chaque bâtiment accepte certains personnages, dans la limite de sa capacité, et produit un
effet sur ses occupants à chaque tour.

| Bâtiment | Capacité | Qui peut entrer | Effet à chaque tour |
|---|---|---|---|
| Atelier de fabrication | 12 | Lutins, fées | Travail : −60 d'énergie, +5 de magie (s'il reste au moins 60 d'énergie) |
| Bureau de poste | 6 | Lutins postiers uniquement | Travail : −60 d'énergie, +5 de magie |
| École de magie | 20 | Êtres fantastiques | Magie : −10 d'énergie, +5 de magie |
| Boutique de jouets | 15 | Humanoïdes | Jeu : −10 d'énergie, +5 de magie (+10 pour un enfant) |
| Aire de jeux (extérieur) | 30 | Tout le monde | Jeu et magie : −10 d'énergie, gain de magie |
| Confiserie | 10 | Tout le monde | Les occupants éveillés mangent ce qui reste dans la réserve |
| Chalet dortoir (×2) | 8 | Humanoïdes, un seul genre par chalet | Repos : +1 d'énergie |
| Enclos des rennes (fermé) | 10 | Une seule espèce de créature | Repos : +1 d'énergie |
| Enclos des loups (ouvert, extérieur) | 10 | Une seule espèce de créature, et les humanoïdes | Repos : +1 d'énergie |
| Réserve, Maison du Père Noël, Tour de l'horloge | – | Personne | Aucun ; la tour de l'horloge affiche la magie totale |

À noter : un enfant joue dans **n'importe quel** bâtiment où il se trouve (+10 de magie par tour
tant qu'il lui reste de l'énergie). Une activité n'a lieu que si le personnage a assez d'énergie.

### 3.4 Déroulement d'un tour

1. Le Père Noël récupère ses **3 actions**.
2. **3 événements aléatoires** se produisent, tirés parmi :
   - **Fatigue** : quelques habitants perdent 20 d'énergie ;
   - **Faim** : quelques habitants perdent 20 de satiété ;
   - **Salissure** : quelques bâtiments deviennent plus sales (propre → correct → sale) ;
   - **Livraison** : un aliment arrive à la réserve (biscuit, chocolat chaud, guimauve, porridge, sucre d'orge, bonbon) ;
   - **Cris** : quelques habitants font du bruit, ce qui les rend plus vulnérables ;
   - **Farce** d'un lutin farceur : +5 de magie pour les humanoïdes qui ne travaillent pas (+10 pour les enfants), −5 pour toutes les créatures ;
   - **Rencontre funeste** (voir 3.5) ;
   - ou rien.
3. Chaque bâtiment applique son effet à ses occupants.
4. Le **résumé du tour** s'affiche : population, magie totale, moyenne, bâtiments sales.
5. La victoire ou la défaite est vérifiée.
6. Vous jouez vos actions, puis le tour suivant commence.

### 3.5 Les loups-garous et les rencontres funestes

- Un loup-garou dont la satiété tombe à 80 ou moins quitte son enclos pour chasser dans un
  bâtiment où se trouvent des humanoïdes (s'il a le droit d'y entrer et qu'il reste de la place).
- Dans un bâtiment où créatures et humanoïdes se côtoient, une créature peut dévorer un humanoïde.
  Le risque dépend :
  - du prédateur : un loup-garou est 5 fois plus féroce que les autres créatures ;
  - de la proie : endormie (75 %), bruyante (50 %) ou calme (25 %).
- La victime **disparaît** du village et chaque humanoïde témoin perd **30 de magie**.

### 3.6 Les actions du Père Noël

Le Père Noël dispose de **3 actions par tour**, non cumulables d'un tour à l'autre.

| Action | Coût | Règle |
|---|---|---|
| Examiner un bâtiment | 1 action | Affiche les occupants et l'état du bâtiment |
| Demander l'entretien | 1 action | Le bâtiment doit être **sale** et **vide** ; la réserve ne s'entretient pas |
| Transférer un personnage | 1 action | Le bâtiment d'arrivée doit l'accepter et ne pas être plein |
| Compter les habitants | Gratuit | |
| Lister les habitants | Gratuit | |

Une action refusée (bâtiment plein, personnage interdit, bâtiment pas sale…) affiche
« Impossible : » suivi de la raison, et **ne coûte pas d'action**.

### 3.7 Conseils de stratégie

- Placez les enfants là où ils jouent : c'est la façon la plus rapide de faire monter la moyenne.
- Renvoyez au dortoir les personnages épuisés pour qu'ils récupèrent.
- Gardez Frosty à l'aire de jeux (en extérieur), sinon il fond.
- Éloignez les humanoïdes des bâtiments où un loup-garou est venu chasser, surtout s'ils dorment.

## 4. Menus

### Lanceur

```
=== Simulations ===
1. Village du Père Noël
0. Quitter
Votre choix :
```

### Menu du Père Noël

```
--- Tour du Père Noël (actions restantes : 3) ---
1. Examiner un bâtiment
2. Demander l'entretien d'un bâtiment
3. Transférer un personnage
4. Afficher le nombre de personnages
5. Afficher tous les personnages
0. Terminer le tour
9. Quitter la simulation
```

Dans chaque liste de choix, `0` annule et revient au menu. Une saisie qui n'est pas un nombre,
ou qui est hors de la liste, est simplement redemandée.

## 5. Scénarios pas à pas

### Scénario 1 – Lancer une partie et observer le village

1. Lancer `mvn -q exec:java`.
2. Taper `1` : l'objectif s'affiche, puis le résumé du tour 1.
3. Taper `4` : « Le nombre de personnages dans le village : 17. »
4. Taper `5` : la liste détaillée des personnages (fatigue, faim, magie, classe).
5. Taper `0` pour terminer le tour : les événements du tour 2 se déroulent.

[À compléter : capture d'écran du résumé de tour.]

### Scénario 2 – Faire entretenir un bâtiment sale

1. Repérer dans le résumé la ligne « Bâtiments sales : … ».
2. Si des personnages s'y trouvent, les transférer ailleurs (action `3`) : un bâtiment doit être vide pour être entretenu.
3. Taper `2`, puis le numéro du bâtiment.
4. Le message « … a été nettoyé. » s'affiche et une action est consommée.
5. Essayer d'entretenir un bâtiment propre : « Impossible : il n'est pas sale », sans perte d'action.

### Scénario 3 – Transférer un personnage

1. Taper `3`.
2. Choisir le bâtiment de départ (seuls les bâtiments occupés sont proposés), par exemple l'aire de jeux.
3. Choisir le personnage, par exemple Lily.
4. Choisir le bâtiment d'arrivée, par exemple la boutique de jouets.
5. Résultat : « Lily est maintenant dans Boutique de jouets. »
6. Essayer ensuite d'envoyer un renne au bureau de poste : le transfert est refusé.

### Scénario 4 – Protéger les habitants des loups-garous

1. Quand une rencontre funeste a lieu, un message l'annonce : la victime a disparu et les témoins ont perdu de la magie.
2. Taper `1` et examiner les bâtiments pour repérer où se trouve le loup-garou.
3. Taper `3` pour éloigner les humanoïdes de ce bâtiment, en priorité ceux qui dorment.

### Scénario 5 – Terminer la partie

- Jouer jusqu'à la victoire ou à la défaite : un message final s'affiche, puis le lanceur revient.
- Ou taper `9` à tout moment : « Partie abandonnée. », retour au lanceur, puis `0` pour quitter.

## 6. Tests et rapports

| Commande | Résultat |
|---|---|
| `mvn clean verify` | Tests JUnit 5 et rapport de couverture dans `target/site/jacoco/index.html` |
| `mvn javadoc:javadoc` | Javadoc dans `target/site/apidocs/`, aussi en ligne : https://jimmylefebvre.github.io/R304-Projet-Simulation/ |

## 7. Problèmes fréquents

| Symptôme | Solution |
|---|---|
| `release version 25 not supported` | Installer un JDK 25, vérifier `java -version` et `JAVA_HOME` |
| Accents mal affichés sous Windows | Lancer `chcp 65001` dans le terminal avant l'application |
| Le programme semble bloqué | Il attend une saisie : taper un numéro puis Entrée |
