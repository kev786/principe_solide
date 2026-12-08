# Package `isp` – Interface Segregation Principle

## Objectif du principe

**Préférer les petites interfaces ciblées.** La dépendance d'une classe à une autre doit être
restreinte à l'interface la plus petite possible : le client d'une classe ne doit pas être forcé de
dépendre de méthodes qu'il n'utilise pas, et ne doit voir que les services dont il a besoin.
Toute classe qui réalise une interface doit implémenter chacune de ses fonctions.

## Ce qu'il résout

- Les classes **obligées d'implémenter des méthodes inutiles** (le robot doit implémenter `eat()`
  et lève une `UnsupportedOperationException`).
- Les « grosses interfaces » (*BigInterface*) qui donnent un comportement flou aux classes clientes.

## Contenu

- `avant` : l'interface `Worker` (`work()` et `eat()`), `HumanWorker`, `RobotWorker` et `Main`.
- `apres` : les interfaces `Workable` et `Eatable`, `HumanWorker` (implémente `Eatable`),
  `RobotWorker` (implémente `Workable`) et `MainISP`.

## Compiler

Depuis la racine du projet `principe-solide` :

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/isp/avant/*.java src/isp/apres/*.java
```

## Exécuter

```bash
java -cp out isp.avant.Main
java -cp out isp.apres.MainISP
```
