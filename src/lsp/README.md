# Package `lsp` – Liskov Substitution Principle

## Objectif du principe

**Les sous-classes doivent être substituables.** On doit pouvoir placer la sous-classe partout où
figure la classe parent. Un sous-type `S` doit être substituable à son type de base `T` dans toute
l'application où `T` est utilisé, sans causer de comportement non désiré. Si `B` et `C` sont des
implémentations de `A`, elles doivent pouvoir être interchangées sans affecter l'exécution du programme.

## Ce qu'il résout

- Les **résultats inattendus** quand un objet d'une sous-classe remplace celui de la classe parent.
- Les **mauvais choix d'héritage** : le carré ne respecte pas tout le contrat de `Rectangle`
  (après `setWidth()`, la hauteur ne doit pas changer, ce qui n'est pas le cas pour le carré).

## Contenu

- `avant` : `Rectangle`, `Square extends Rectangle` et `Mainlsp` (on attend une aire de 20 et on obtient 16).
- `apres` : l'interface `Shape`, `Square` et `Rectangle` qui l'implémentent, et `Mainlsp2`.

## Compiler

Depuis le dossier `src` :

```bash
javac lsp/avant/*.java lsp/apres/*.java
```

## Exécuter

Depuis le dossier `src` :

```bash
java lsp.avant.Mainlsp
java lsp.apres.Mainlsp2
```
