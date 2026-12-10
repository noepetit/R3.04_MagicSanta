[![CI](https://github.com/noepetit/R3.04_MagicSanta/actions/workflows/ci.yml/badge.svg)](https://github.com/noepetit/R3.04_MagicSanta/actions/workflows/ci.yml)

# MagicSanta

le github : https://github.com/noepetit/R3.04_MagicSanta

MagicSanta est un jeu de simulation réalisé en Java dans le cadre de la ressource **R3.04 — Qualité de développement** en BUT Informatique.

Le joueur incarne le Père Noël. Son objectif est de faire monter la magie totale du village avant Noël. À chaque tour, les habitants effectuent leurs activités, les bâtiments peuvent se salir et les lycanthropes évoluent au sein de leurs meutes. Le joueur peut examiner les bâtiments, les entretenir et déplacer des habitants.

## Compiler et lancer le jeu

Le projet nécessite un **JDK 25** et **Maven**. Pour vérifier que Maven utilise la bonne version de Java, lancez `mvn -v`.

Depuis la racine du dépôt, compilez le projet.

```bash
mvn compile
```

Pour lancer la **version console** :

```bash
java -cp target/classes fr.santa.magic.Main
```

Pour lancer la **version graphique** :

```bash
java -cp target/classes fr.santa.magic.MainGui
```

## Tests et couverture

```bash
mvn test
```

Cette commande lance les tests JUnit et génère le rapport de couverture JaCoCo. Le rapport est disponible dans `target/site/jacoco/index.html`.

## Documentation Java

Pour générer la Javadoc :

```bash
mvn javadoc:javadoc
```

Ouvrez `target/reports/apidocs/index.html` dans un navigateur pour consulter la documentation.

## Gestion du hasard

- En jeu, `Simulation` utilise un seul objet `Random` et le partage avec les classes qui en ont besoin.
- Ces classes reçoivent le générateur dans leur constructeur et le conservent dans un attribut `private final`. Elles utilisent ce générateur partagé pour leurs tirages.
- `Math.random()` est interdit dans le projet. Le test `NoMathRandomTest` vérifie cette règle lors de `mvn test`.
- Dans les tests qui utilisent le hasard, on peut fixer une graine avec `new Random(42)` pour reproduire les mêmes tirages.

## Équipe

- Milann Becherini
- Noé Petit
- Abdelrahmane Reguig
- Timéo Tastet
