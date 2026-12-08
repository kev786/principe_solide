# exemple-solide

Projet Java qui reprend les exemples du support **INF463 – Principes SOLID**
(INF463 : Développement sous Java CMS, Université de Yaoundé I, 2026-2027).

**Auteur :** KOUAWA BOUDA RYAN KEVIN **Matricule :** 23U2557

## Ce qui est fait

Pour chacun des cinq principes SOLID, le projet contient un package avec les exemples du cours :

| Package | Principe                        | Exemple du cours                                                    |
| ------- | ------------------------------- | ------------------------------------------------------------------- |
| `srp`   | Single Responsibility Principle | `Book` / `BookSRP`, `BookPrinter`, `BookSaver`, `BookBusinessLogic` |
| `ocp`   | Open-Closed Principle           | `AreaCalculator` / `Shape`, `Rectangle`, `Circle`                   |
| `lsp`   | Liskov Substitution Principle   | `Rectangle`, `Square` / `Shape`                                     |
| `isp`   | Interface Segregation Principle | `Worker`, `HumanWorker`, `RobotWorker` / `Workable`, `Eatable`      |
| `dip`   | Dependency Inversion Principle  | `OrderProcessor`, `MySQLDatabase` / `Database`, `MongoDBDatabase`   |

Dans chaque package :

- le sous-package `avant` contient le code qui **ne respecte pas** le principe ;
- le sous-package `apres` contient le code **refactoré** qui le respecte ;
- un `README.md` explique l'objectif du principe, ce qu'il résout et comment compiler le package.

## Structure

```
principe-solide/
├── README.md
└── src/
    ├── srp/  (README.md, avant/, apres/)
    ├── ocp/  (README.md, avant/, apres/)
    ├── lsp/  (README.md, avant/, apres/)
    ├── isp/  (README.md, avant/, apres/)
    └── dip/  (README.md, avant/, apres/)
```

## Prérequis

Un JDK 17 ou plus récent (`java -version` et `javac -version`). Aucun outil de build n'est nécessaire.

## Compiler tout le projet

Depuis la racine du projet `principe-solide` :

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
```

## Exécuter

```bash
java -cp out srp.avant.Main
java -cp out srp.apres.MainSRP

java -cp out ocp.avant.Main
java -cp out ocp.apres.Main

java -cp out lsp.avant.Mainlsp
java -cp out lsp.apres.Mainlsp2

java -cp out isp.avant.Main
java -cp out isp.apres.MainISP

java -cp out dip.avant.Main
java -cp out dip.apres.Main
```

Pour compiler un seul principe, voir le `README.md` de son package.
