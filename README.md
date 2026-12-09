# Ma liste de courses

Application Android native en Kotlin pour préparer une liste de courses simple et la retrouver hors ligne.

## Fonctionnalités

- Ajouter un article avec une quantité et une catégorie.
- Cocher les articles achetés et supprimer ceux qui ne sont plus utiles.
- Effacer les articles terminés en une action.
- Retrouver la liste après fermeture ou redémarrage de l'application : stockage local avec `SharedPreferences`.
- Programmer un rappel système 30 minutes à l'avance. Android demande la permission de notifications uniquement lorsque l'utilisateur active le rappel. En cas de refus, la liste reste entièrement utilisable.
- Interface en français, adaptée aux petits écrans et déroulante.

## Architecture

- `data/ShoppingItem.kt` : modèle d'un article.
- `data/ShoppingRepository.kt` : lecture et écriture locale de la liste.
- `ui/ShoppingViewModel.kt` : état et règles (validation, ajout, coche, suppression).
- `MainActivity.kt` : interface Android et événements utilisateur.
- `reminders/` : programmation et réception de la notification Android.

Room n'est pas utilisé : le modèle ne contient qu'une seule petite liste, sans relations ni requêtes complexes. `SharedPreferences` avec JSON convient à ce périmètre et évite une dépendance supplémentaire.

## Ouvrir et compiler

Ouvrir ce dossier dans Android Studio ou Visual Studio Code. Le JDK et le SDK Android doivent être configurés. Le Gradle Wrapper fourni utilise Gradle 8.11.1, compatible avec Android Gradle Plugin 8.9.2. Une connexion réseau peut être nécessaire lors de la première compilation pour télécharger Gradle et les plugins :

```powershell
.\gradlew.bat assembleDebug
```

L'APK sera produit dans `app/build/outputs/apk/debug/`.

- SDK de compilation : Android 36
- Version minimale : Android 7.0 (API 24)
- Cible : Android 15 (API 35)
- Identifiant d'application : `fr.example.listecourses`

## Vérification manuelle conseillée

1. Ajouter plusieurs articles et vérifier la validation d'un nom vide.
2. Cocher un article, fermer l'app puis la rouvrir : les articles et coches doivent être conservés.
3. Tourner l'appareil ou l'émulateur et vérifier que l'affichage se reconstruit avec les mêmes données.
4. Programmer un rappel, autoriser les notifications, puis vérifier sa réception. Refuser ensuite l'autorisation et vérifier que la liste fonctionne toujours.
5. Tester la suppression d'un article et « Effacer terminés ».

## Vie privée

Aucun compte, aucune API réseau et aucune donnée personnelle ne sont nécessaires. La liste est stockée localement. La permission de notification est facultative.

## État de compilation et lancement

Un APK de débogage a été compilé et signé avec les outils Android locaux. La compilation Kotlin et la signature ont été vérifiées. L’application a ensuite été lancée dans l’émulateur et son fonctionnement confirmé. Pour reconstruire le projet, utiliser le Gradle Wrapper indiqué plus haut.

