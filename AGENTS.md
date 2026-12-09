# Instructions de l'agent

## Projet
Application Android native en Kotlin : « Ma liste de courses ».

## Structure attendue
- Garder l'affichage dans `MainActivity.kt` et la logique de l'état dans `ui/ShoppingViewModel.kt`.
- Garder la persistance dans `data/ShoppingRepository.kt`.
- Garder la programmation et la réception des rappels dans `reminders/`.
- Utiliser des noms et des commentaires en français lorsque cela clarifie le comportement.

## Contraintes
- Toute validation doit avoir un comportement compréhensible dans l'interface.
- La liste doit rester utilisable hors ligne et après fermeture de l'application.
- Les permissions doivent être demandées au moment où la fonctionnalité correspondante est utilisée. Le refus d'une permission facultative ne doit pas bloquer les fonctions principales.
- Ne pas ajouter de secret, clé d'API, données personnelles ni donnée de démonstration présentée comme réelle.
- Préserver le périmètre volontairement simple et expliquer toute dépendance ou tout choix d'architecture dans le README.
