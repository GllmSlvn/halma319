# H A L M A - Jeu de dame chinoise

Halma est une implémentation du jeu de dame chinoise sur un plateau en forme d'étoile.
Ce projet permet de jouer contre d'autres joueurs humains ou contre une IA.

## Fonctionnalités

* Jeu pour 3 ou 6 joueurs uniquement
* Plateau de différentes grandeurs
* Profils de compilation pour deux IA différentes : keksli et madmax
* Architecture logicielle basée sur les patrons MVC, Blackboard et Factory
* Test unitaires et d'intégration via JUnit 4.13.1
* Couverture de code assurée avec JaCoCo (90%)
* Intégration continue configuré avec le pipeline GitLab (.gitlab.yml)

### Code
* Java 22 (ou supérieur) 
* Maven

### Installation et exécution

* Cloner le dépôt
```bash
git clone https://gitlab.info.uqam.ca/inf2050/2025-hiver/halma319.git
  ```
* Compiler et lancer selon la grandeur du plateau et le nom des joueurs désirés. Un joueur humain peut être remplacé par un joueur IA en utilisant le terme "AI".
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
* Contrôleur : Lecture des entrées de l'utilisateur et choix des déplacaments autorisés.

## Tests et qualité

* Tests unitaires et d'intégration avec JUnit 4.13.1
```bash
mvn clean test   # lance les tests unitaires
mvn clean verify # compile et lance les tests d'intégration
```
* Couverture du code
  * plugin JaCoCo configuré pour 90% de couverture
  * conformité à la norme `google_checks.xml`

## Développeurs
* Sylvie Valois
* Massinissa Aklouche
* Guillaume Sylvain

 








