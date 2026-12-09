# Décisions de conception

## Clé du stock de nourriture (#23)

- **Décision :** la réserve (#32) stocke ses quantités dans une `EnumMap<FoodKind, Integer>`.
- **Clé :** un nouvel enum `FoodKind` liste les 6 sortes de nourriture (biscuit, chocolat chaud, guimauve, gruau d'avoine, sucre d'orge, bonbon). Chaque sous-classe de `Food` renvoie sa sorte avec `getKind()`.
- **Pourquoi pas les classes comme clés :** une `EnumMap` est plus simple et plus rapide qu'une `Map<Class<? extends Food>, Integer>`, et elle se limite aux 6 sortes connues.
- **`FoodType` est conservé :** il indique seulement si un aliment est solide ou liquide, il ne permet donc pas de distinguer les sortes.
- **Valeurs nutritives :** ce sont des entiers, définis dans `GameConfig` (`*_NUTRITION`). Un vrai repas (gruau d'avoine) nourrit plus qu'une sucrerie. Manger est plafonné à `MAX_STAT` (100).

## Récupération de la fatigue (#18)

- **Décision :** la fatigue ne baisse que dans `Character.endOfTurn(boolean inRestBuilding)`, quand le personnage est dans un bâtiment de repos (un dortoir pour les humanoïdes, un enclos pour les créatures).
- **`RestActivity` ne modifie plus la fatigue :** sinon un humanoïde dans un dortoir récupérerait deux fois par tour, et les créatures ne récupéreraient jamais, car un enclos n'a pas de `RestActivity`.
- **Pas de place :** si aucun bâtiment de repos n'a de place, `Village.sendToRest` laisse le personnage où il est. Il reste au repos, sans activité, et sa fatigue ne baisse pas. Il réessaie au tour suivant.
