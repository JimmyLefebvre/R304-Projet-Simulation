# Fichier listant des exemples de prompts IA utilisés

- Contexte : projet Maven Java 25, sources dans src/main/java, tests dans src/test/java, package racine VillagePereNoel. Crée la branche docs/javadoc depuis main à jour : git checkout main && git pull && git checkout -b docs/javadoc.

Tâche : ajouter de la Javadoc et des commentaires dans tous les fichiers .java. Tu ne modifies AUCUNE ligne de code : uniquement des commentaires.

Règles absolues :
- Ne change ni logique, ni signature, ni import, ni nom, ni indentation du code existant. Ne reformate pas les fichiers. Ne supprime rien.
- Garde les commentaires existants, y compris les marqueurs TODO(...). Tu peux compléter une Javadoc existante (@param, @return, @throws manquants) et corriger une faute d'orthographe évidente, rien de plus.
- Tout est en français, sans tiret cadratin. Le code et les identifiants restent en anglais.

Javadoc (src/main) :
- Toute classe, interface, enum et record : une phrase qui dit son rôle et, si utile, sa règle métier (qui est accepté, ce qu'elle garantit).
- Toute méthode et tout constructeur public ou protected qui n'est pas un simple getter ou setter : une phrase de rôle, plus @param, @return et @throws quand ils apportent une information. Pour les exceptions, précise la condition de levée.
- Méthodes redéfinies (@Override) : ne documente que si le comportement spécifique à la classe n'est pas évident (par exemple isAllowed, onPresence, onArrival, onDeparture dans les bâtiments). Sinon, rien.
- Getters, setters, constantes et champs privés évidents : aucune Javadoc.
- Pour les méthodes du patron Template Method de Building (welcome, tick, clean, dirty), documente l'ordre des étapes.
- Les méthodes qui lèvent UnsupportedOperationException avec un TODO : indique dans la Javadoc "Non implémenté pour l'instant".

Commentaires de ligne (// ) :
- Uniquement là où le code n'est pas clair : conditions composées, cas limites, ordre d'opérations qui compte (par exemple dans Character.moveTo), plafonnements et bornes, choix surprenants, itération avec suppression via Iterator.
- Un commentaire explique le pourquoi, jamais le quoi. Interdit : "// incrémente le compteur", "// retourne le nom", ou tout commentaire qui répète la ligne.
- Maximum une ligne par commentaire quand c'est possible. En cas de doute, n'en mets pas.

Tests (src/test) :
- Une Javadoc d'une phrase par classe de test (ce qu'elle vérifie).
- Pas de Javadoc sur les méthodes @Test dont le nom est explicite. Un commentaire // seulement si une valeur attendue n'est pas évidente (par exemple 51 = INITIAL_MAGIC + 1).

Ordre de travail : package par package (buildings, Characters, creatures, humanoids, exceptions, utils, simulation, puis src/test). Ne touche pas aux fichiers non .java.

Vérifications obligatoires :
1. Le diff ne doit contenir que des commentaires. Lance :
   git diff -U0 | grep -E '^[+-]' | grep -vE '^(\+\+\+|---)' | grep -vE '^[+-]\s*(//|/\*|\*|\*/)' 
   La sortie doit être vide. Si elle ne l'est pas, annule ces modifications de code.
2. mvn clean verify : tous les tests passent, même nombre de tests qu'avant.
3. mvn javadoc:javadoc : aucune erreur.

Commit : un seul commit, message exact "docs: javadoc et commentaires". Ne pousse pas, ne crée pas de pull request.

À la fin, affiche seulement : le nombre de fichiers modifiés, le résultat des trois vérifications, et la liste des endroits où tu as hésité.

- En te basant sur la consigne du projet par rapport à la documentation, génère moi tous les documents nécessaires que je vais par la suite retravailler.
