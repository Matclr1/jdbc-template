# JDBC : Java 25 + MySQL

## Démarrer

Ouvrir ce dossier dans VS Code, puis « Dev Containers: Reopen in Container ».
Deux conteneurs démarrent : `app` (Java 25, là où on code) et `db` (MySQL 9.7).

## Lancer le programme

Le plus simple : le lien « Run » au-dessus de la méthode `main` (le driver MySQL de `lib/`
est ajouté automatiquement). En ligne de commande :

```bash
javac -d out $(find src/main/java -name '*.java')
java -cp "out:lib/*" be.ifapme.todo.Main
```

## Organisation du code

Un package de base (`be.ifapme.todo`), puis **un dossier par module métier**, et dans chaque module
un dossier par rôle :

```
src/main/java/be/ifapme/todo/
├── Main.java              ouvre la connexion, assemble les pièces, lance
└── <module>/              un module par sujet métier (ex. task)
    ├── models/            les entités et leurs règles
    ├── exceptions/        les erreurs métier
    ├── repositories/      ranger et retrouver les données (le contrat, puis ses implémentations)
    ├── actions/           un cas d'usage par classe, nommé par un verbe métier
    └── console/           ce que voit l'utilisateur (menu, saisie, affichage)
```

Dans un module, les dépendances vont dans un seul sens : `console` → `actions` → `repositories` → `models`.

La ligne `package ...;` en haut du fichier doit suivre le chemin du dossier. Un fichier
créé depuis l'explorateur de VS Code la reçoit automatiquement.

## Ouvrir MySQL en ligne de commande

```bash
mysql -h db -ustudent -pstudent todo
```

## Remettre la base à zéro

Depuis la machine hôte, dans ce dossier :

```bash
docker compose down -v
```

Le script `initdb/01-task.sql` recrée la table et les données au prochain démarrage.
