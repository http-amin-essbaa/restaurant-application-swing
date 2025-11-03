# mini-projet-swing-3

## Description
Application de type "Restaurant" écrite en Java Swing avec une base MySQL. Fournit une interface Auth/Client/Admin pour gérer les plats et les commandes.

## Fonctionnalités principales
- Authentification (login) — voir [`views.Auth`](src/views/Auth.java)  
- Interface Admin pour gestion des plats et commandes — voir [`views.Admin`](src/views/Admin.java)  
- Interface Client pour passer des commandes — voir [`views.Client`](src/views/Client.java)  
- Contrôleurs pour commandes, plats et utilisateurs — [`controllers.OrdersControllers`](src/controllers/OrdersControllers.java), [`controllers.PlatesControllers`](src/controllers/PlatesControllers.java), [`controllers.UserController`](src/controllers/UserController.java)  
- Exportation de tables en CSV — [`assets.ExportTableToCSVFile`](src/assets/ExportTableToCSVFile.java)  
- Connexion à MySQL via JDBC — [`db.Conn`](src/db/Conn.java)

## Installation (prérequis)
1. Java JDK 11+ installé.
2. MySQL (ou compatible) installé et une base de données créée.
3. Le driver JDBC MySQL (mysql-connector-java) disponible dans `lib/` ou ajouté au classpath.
4. Cloner le dépôt ou copier le projet dans votre workspace.

Configurer la connexion DB dans [`src/db/Conn.java`](src/db/Conn.java) (IP, PORT, DATABASE, USER, PASSWORD).

## Compilation et exécution
- Depuis un IDE Java (recommandé) : ouvrir le projet et lancer la classe principale [`App.main`](src/App.java).
- En ligne de commande :
  - Compiler : javac -d bin -cp "lib/*" src/**/*.java
  - Lancer : java -cp "bin;lib/*" App
(ou adapter le classpath selon votre OS)

## Utilisation (exemples)
1. Lancer l'application (classe [`App`](src/App.java)). Une fenêtre Swing s'ouvre avec l'écran d'authentification.
2. Se connecter en tant qu'admin pour ajouter/modifier plats et gérer commandes.
3. Se connecter en tant que client pour parcourir le menu et créer une commande.
4. Les opérations principales sont implémentées via :
   - [`controllers.OrdersControllers`](src/controllers/OrdersControllers.java) — récupérer/ajouter/changer état des commandes.
   - [`modules.Orders`](src/modules/Orders.java), [`modules.Plates`](src/modules/Plates.java), [`modules.Users`](src/modules/Users.java) — accès DB métiers.

Exemple d'appel (conceptuel) : l'ajout d'une commande client utilise [`controllers.OrdersControllers.addOrderByClient`](src/controllers/OrdersControllers.java).

## Données exemples
Le menu des plats est fourni dans : [platesMenu.csv](platesMenu.csv)
Exemple d'entrée CSV :
Index,Plate,Description,Price
1,Hamburger,Classic beef hamburger,10.99$

## Dépendances
- Java Standard Library (Swing, JDBC)
- MySQL JDBC Driver (mysql-connector-java) — placer dans `lib/` ou ajouter via votre gestionnaire de dépendances.

## Auteur
Auteur : Amine 
