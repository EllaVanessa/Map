# LAB 11 — GPS et Google Maps Activity

## Réalisé par
Ella Vanessa MUGISHA

## Objectif du TP

Ce laboratoire a pour objectif de :

- Intégrer Google Maps dans une application Android
- Utiliser l’API Google Maps
- Demander les permissions de localisation
- Récupérer la position GPS de l’utilisateur
- Afficher un marker dynamique sur la carte
- Déplacer automatiquement la caméra vers la position actuelle

---

# Technologies utilisées

- Android Studio
- Java
- Google Maps SDK for Android
- Google Cloud Platform
- Android Emulator

---

# Structure du projet

Le projet contient principalement :

- `MainActivity.java`
- `activity_main.xml`
- `AndroidManifest.xml`
- Google Maps API Key
- Gestion des permissions runtime

---

# Étapes réalisées

## 1. Création du projet Android

Création d’un projet Android avec :

- Empty Activity
- Langage Java

---

## 2. Génération de la clé Google Maps API

- Création d’un projet Google Cloud
- Activation de Maps SDK for Android
- Génération d’une API Key
- Ajout de la clé dans le projet

---

## 3. Permissions Android

Ajout des permissions :

```xml
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION"/>
<uses-permission android:name="android.permission.INTERNET"/>
