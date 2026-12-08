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

Depuis le dossier `src` :

```bash
javac ocp/avant/*.java ocp/apres/*.java
```

## Exécuter

Depuis le dossier `src` :

```bash
java ocp.avant.Main
java ocp.apres.Main
```
