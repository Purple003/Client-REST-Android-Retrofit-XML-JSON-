# TP: Android Retrofit REST Client

Ce projet est une application Android qui consomme un service REST pour la gestion de comptes bancaires.

## Fonctionnalités

*   **CRUD Comptes** : Création, Lecture, Mise à jour et Suppression de comptes bancaires.
*   **Support Multi-Format** : Gestion des formats JSON et XML pour les échanges de données avec l'API.
*   **Affichage Dynamique** : Utilisation de `RecyclerView` pour afficher la liste des comptes de manière optimisée.
*   **Client Réseau** : Implémentation via Retrofit pour une gestion robuste des appels HTTP.

## Technologies Utilisées

*   **Langage** : Java
*   **Framework Réseau** : Retrofit 2
*   **Convertisseurs** : Gson (JSON) / SimpleXML (XML)
*   **Composants UI** : RecyclerView, CardView, Dialogs

## Prérequis

*   Android Studio
*   JDK 1.8 ou supérieur
*   Connexion à l'API backend (vérifier l'URL de base dans la configuration Retrofit)

## Installation et Exécution

1.  Cloner ce dépôt sur votre machine.
2.  Ouvrir le projet ("Open an existing Android Studio project") dans Android Studio.
3.  Laisser Gradle synchroniser les dépendances.
4.  Configurer l'adresse IP de l'API si nécessaire (dans l'instance Retrofit).
5.  Lancer l'application sur un émulateur (AVD) ou un appareil Android physique.
