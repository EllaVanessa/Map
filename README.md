# LAB 11 — GPS et Google Maps Activity

## Réalisé par
Ella Vanessa MUGISHA

---

# Objectif du TP

L’objectif de ce TP est de développer une application Android utilisant Google Maps afin d’afficher la position GPS de l’utilisateur sur une carte interactive.

Fonctionnalités réalisées :

- Intégration de Google Maps
- Utilisation du GPS Android
- Gestion des permissions runtime
- Affichage d’un marker dynamique
- Zoom automatique sur la position

---

# Configuration Google Maps

Une clé API Google Maps a été générée via Google Cloud Platform puis ajoutée dans le projet Android.

<img width="724" height="337" alt="Capture d&#39;écran 2026-05-20 151925" src="https://github.com/user-attachments/assets/e60cf627-664f-43ad-81e6-affb4691e58d" />


---


# Implémentation GPS et Google Maps

L’application utilise :

- Google Maps SDK
- LocationManager
- GPS_PROVIDER
- requestLocationUpdates()

Un marker dynamique suit automatiquement la position GPS de l’utilisateur.


---

# Permission Runtime

Lors du lancement de l’application, Android demande l’autorisation d’accéder à la localisation.

<img width="387" height="787" alt="Capture d&#39;écran 2026-05-20 161236" src="https://github.com/user-attachments/assets/02bdbc34-8dcb-475d-a228-d4939bd1429a" />


---

# Simulation GPS

L’émulateur Android Studio a été utilisé pour simuler la position GPS vers Marrakech.

<img width="389" height="789" alt="Capture d&#39;écran 2026-05-20 162523" src="https://github.com/user-attachments/assets/13688cd4-e9a9-4940-a991-9fa07e534253" />


---

# Résultat final

L’application affiche :

- Google Maps
- la position GPS simulée
- un marker dynamique
- un zoom automatique sur Marrakech

<img width="389" height="789" alt="Capture d&#39;écran 2026-05-20 162523" src="https://github.com/user-attachments/assets/bc1275c1-29cc-41e0-8f10-9111e37531b7" />

---

# Difficultés rencontrées

- Dépendances Google Maps
- Permissions runtime
- Position GPS bloquée sur Googleplex
- Configuration Google Cloud Billing

---

# Conclusion

Ce TP a permis de comprendre :

- l’intégration de Google Maps dans Android
- l’utilisation du GPS Android
- la gestion des permissions runtime
- la simulation GPS dans Android Studio
