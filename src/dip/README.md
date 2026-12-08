# Package `dip` – Dependency Inversion Principle

## Objectif du principe

Les modules de **haut niveau** (métier) ne doivent pas dépendre des modules de **bas niveau**
(implémentation). Les modules d'une application doivent dépendre d'**abstractions** : les
abstractions ne dépendent pas des détails, ce sont les détails qui dépendent des abstractions.
Une classe ne doit pas connaître l'implémentation de ses dépendances.

## Ce qu'il résout

- Le **fort couplage** entre la logique métier et les détails d'implémentation
  (`OrderProcessor` créait lui-même un `MySQLDatabase`).
- L'impossibilité de **changer d'implémentation** (MySQL, MongoDB...) sans modifier la classe métier.
- La **difficulté à réutiliser** une classe sans réutiliser les classes dont elle dépend.

## Contenu

- `avant` : `MySQLDatabase`, `OrderProcessor` (dépend directement de `MySQLDatabase`) et `Main`.
- `apres` : l'interface `Database`, `MySQLDatabase` et `MongoDBDatabase` qui l'implémentent,
  `OrderProcessor` (reçoit une `Database` dans son constructeur) et `Main`.

## Compiler

Depuis la racine du projet `principe-solide` :

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/dip/avant/*.java src/dip/apres/*.java
```

## Exécuter

```bash
java -cp out dip.avant.Main
java -cp out dip.apres.Main
```
