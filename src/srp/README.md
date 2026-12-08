# Package `srp` – Single Responsibility Principle

## Objectif du principe

**Une classe = une seule responsabilité.** Un module (fonction, classe, paquet) ne devrait avoir
qu'**une seule raison de changer**. La responsabilité d'une classe, c'est ce qu'elle **sait** et ce
qu'elle est capable de **faire**.

## Ce qu'il résout

- La **faible cohésion** : une classe qui fait plusieurs choses est difficile à comprendre.
- Le **fort couplage** et la **faible maintenabilité** : modifier un élément (affichage, sauvegarde...)
  oblige à modifier la même classe, avec le risque de casser le reste.
- La mauvaise **réutilisabilité** du code.

## Contenu

- `avant` : `Book` (4 responsabilités : données, affichage, sauvegarde, emprunt) et `Main`.
- `apres` : `BookSRP` (données), `BookPrinter` (présentation), `BookSaver` (persistance),
  `BookBusinessLogic` (logique métier) et `MainSRP`.

## Compiler

Depuis le dossier `src` :

```bash
javac srp/avant/*.java srp/apres/*.java
```

## Exécuter

Depuis le dossier `src` :

```bash
java srp.avant.Main
java srp.apres.MainSRP
```
