# Package `ocp` – Open-Closed Principle

## Objectif du principe

**Étendre sans modifier.** Les entités logicielles (classes, packages...) doivent être
**ouvertes à l'extension** (on peut ajouter des fonctionnalités non prévues à la création) et
**fermées à la modification** (les changements introduits ne modifient pas le code existant).
L'**abstraction** et le **polymorphisme** sont les moyens d'y parvenir.

## Ce qu'il résout

- La **rigidité** : chaque évolution oblige à modifier du code existant.
- La **fragilité** : modifier une partie du code entraîne des erreurs dans d'autres parties,
  déjà testées et livrées en production.

## Contenu

- `avant` : `AreaCalculator` (utilise `instanceof` : il faut le modifier pour chaque nouvelle forme),
  `Rectangle`, `Circle` et `Main`.
- `apres` : l'interface `Shape`, `Rectangle` et `Circle` qui l'implémentent, `AreaCalculator`
  (qui appelle simplement `shape.calculateArea()`) et `Main`.

## Compiler

Depuis la racine du projet `principe-solide` :

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/ocp/avant/*.java src/ocp/apres/*.java
```

## Exécuter

```bash
java -cp out ocp.avant.Main
java -cp out ocp.apres.Main
```
