# Application de Gestion des Étudiants (Lab Android)

## 📝 Présentation du Projet
Cette application Android est une solution minimaliste pour la gestion d'une base de données d'étudiants. Elle utilise une base de données **SQLite** embarquée pour stocker les informations localement sur l'appareil.

L'objectif de ce lab était de mettre en œuvre une architecture propre séparant la couche métier, la couche d'accès aux données (DAO) et l'interface utilisateur.

## ✨ Fonctionnalités
*   **Ajout :** Enregistrer un nouvel étudiant (Nom et Prénom).
*   **Recherche :** Trouver un étudiant spécifique via son identifiant unique (ID).
*   **Suppression :** Retirer un étudiant de la base de données par son ID.
*   **Visualisation :** Liste dynamique mise à jour en temps réel affichant tous les étudiants enregistrés.
*   **Persistance :** Les données sont conservées même après la fermeture de l'application.

## 🛠 Technologies Utilisées
*   **Langage :** Java
*   **Base de données :** SQLite (via `SQLiteOpenHelper`)
*   **Interface :** XML Layouts avec composants Material Design
*   **Outils :** Android Studio

## 📂 Structure du Code
*   `projet.fst.ma.app.classes` : Modèle de données (`Etudiant`).
*   `projet.fst.ma.app.util` : Utilitaire de base de données (`MySQLiteHelper`).
*   `projet.fst.ma.app.service` : Logique CRUD (`EtudiantService`).
*   `com.example.lab15dev` : Activité principale et gestion de l'UI.

---

## 📽 Démonstration Vidéo
Vous trouverez ci-dessous la démonstration du fonctionnement de l'application :

<!-- Note : Pour afficher la vidéo, assurez-vous qu'elle est dans le même dossier que ce fichier -->
[Lancer la vidéo de démonstration](https://github.com/ABDONOKRA/developementmobile-lab15x/issues/1)

---

## 🚀 Comment lancer le projet
1.  Cloner ou ouvrir le projet dans **Android Studio**.
2.  Attendre la synchronisation **Gradle**.
3.  Connecter un émulateur ou un appareil physique.
4.  Cliquer sur le bouton **Run 'app'**.

---
*Réalisé dans le cadre du module Développement Mobile.*
