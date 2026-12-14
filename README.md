# H A L M A - Jeu de dame chinoise

Halma est une implémentation du jeu de dame chinoise sur un plateau en forme d'étoile.
Ce projet permet de jouer contre d'autres joueurs humains ou contre une IA.

## Fonctionnalités

### L'aspect jeu

* Jeu pour 3 ou 6 joueurs uniquement
* Plateau de différentes grandeurs
* Profils de compilation pour deux IA différentes : keksli et madmax

### L'aspect technique

* Architecture logicielle basée sur les patrons MVC, Blackboard et Factory
* Tests unitaires et d'intégration via JUnit 4.13.1
* Couverture de code assurée avec JaCoCo (90%)
* Intégration continue configurée avec le pipeline GitLab (.gitlab-ci.yml) et GitHub (.github/workflow/maven.yml)

## Exigences système

* [Java, JDK-22](https://www.oracle.com/ca-en/java/technologies/downloads/#java22) (ou supérieur)
* [Maven](https://www.baeldung.com/install-maven-on-windows-linux-mac)

## Téléchargement du jeu

* [halma.jar](https://inf2050.pages.info.uqam.ca/2025-hiver/halma319/halma.jar).
* Ouvrir le terminal  et exécuter :
```bash
java -jar <chemin>/halma.jar <grandeur_plateau> <nom_joueur1> <nom_joueur2> ...
```
* Pour d'autres options d'exécutions (avec IA ou profils), consultez la section [Exécution](#exécution). Remplacer `target` par le chemin relatif ou absolu vers votre fichier `.jar`.

## Installation du projet localement

* Cloner le dépôt
```bash
git clone https://gitlab.info.uqam.ca/inf2050/2025-hiver/halma319.git
```
* Compiler le logiciel et produire un fichier exécutable `.jar` :
```bash
mvn clean package
```

### Exécution

* Lancer selon la grandeur du plateau et les noms des joueurs désirés. Un joueur humain peut être remplacé par un joueur IA en utilisant le terme "AI".
```bash
mvn exec:java "-Dexec.args=1 Max Quentin Hafedh"
java -jar target/halma.jar 1 Max Quentin Hafedh
```
* Avec IA (madmax par défaut)
```bash
mvn exec:java "-Dexec.args=1 AI Quentin Hafedh"
java -jar target/halma.jar 1 AI Quentin Hafedh
```
* Avec Profils
```bash
mvn exec:java -Pkeksli "-Dexec.args=2 Max AI Ryan Hafedh Maram Roman"
java -jar target/halma.jar 2 Max AI Ryan Hafedh Maram Roman
```

## Architecture du projet

Le projet suit une architecture MVC

* Modèle : Gestion des règlements, état du plateau et validation des déplacements.
* Vue : Interface utilisateur via la console du terminal.
* Contrôleur : Lecture des entrées de l'utilisateur et choix des déplacements autorisés.

## Qualité et tests

* Tests unitaires et d'intégration avec JUnit 4.13.1
* Exécution des tests avec le plugin Surefire
```bash
  mvn clean test   # lance les tests unitaires
  mvn clean verify # compile et lance les tests d'intégration
```
* Test de mutation avec le plugin Pitest
* plugin JaCoCo configuré pour 90% de couverture
* conformité au formatage `google_checks.xml`

## Documentation

* Voir la [Javadoc](https://inf2050.pages.info.uqam.ca/2025-hiver/halma319/).

## Développeurs

* Guillaume Sylvain
* Massinissa Aklouche
* Sylvie Valois

 







