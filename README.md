[![CI](https://github.com/noepetit/R3.04_MagicSanta/actions/workflows/ci.yml/badge.svg)](https://github.com/noepetit/R3.04_MagicSanta/actions/workflows/ci.yml)
# R3.04 Qualité de Dev

## Équipe :
* BECHERINI Milann ;
* TASTET Timéo ;
* REGUIG Abdelrahmane ;
* PETIT Noé ;

## Couverture de tests (JaCoCo)

Lancer les tests et générer le rapport :

```bash
mvn test
```

Le rapport HTML est ensuite disponible dans :

```
target/site/jacoco/index.html
```

Ouvre ce fichier dans un navigateur pour voir le pourcentage de couverture par classe.

## Gestion du hasard
* Tous le hasard du jeu passe par un seul objet **`Random`** dans `Simulation`.
* Les classes qui tirent au hasard le reçoivent par leur constructeur et le garde avec un `private fianl` -> ne jamais créer son random, Random n'est jamais static.
* `Math.random` est interdit, un test `NoMathRandomTest` vérifie tous les fichiers à chaque `mvn test.
* Dans les tests, on crée `new Random(42)` pour que les résultats soient reproductibles.
