Journal de développement

Séance 1 — 7 décembre 2026 — choix du sujet

Outil/modèle :rien.
Mon choix : j’ai choisi la liste de courses. Le périmètre retenu comprend l’ajout d’articles, les quantités, les catégories, les coches et la sauvegarde locale. Les autres sujets (comme celui de base lors du pitch )ont été écartés pour rester sur mon choix.

Séance 2 — 9 décembre 2026 — réalisation de l’application
Outil/modèle :Codex.
Résultat retenu : J'ai créé l’interface, le stockage local et un rappel facultatif par notification. Ensuite Codex à pris le relais, les vues Android classiques et `SharedPreferences` ont été retenus à la place de Compose et Room, car cette petite liste ne nécessite pas de base relationnelle. J’ai aussi demandé des précisions sur le menu du clavier et l’alerte de notification.
Erreur et correction :la compilation a rejeté `singleLine`. Codex a remplacé cette propriété par `isSingleLine` et recompilé les sources.

Séance 3 — 9 décembre 2026 — compilation et utilisation
Outil/modèle : Codex, compilateur Kotlin et outils Android SDK.
Demande résumée :produire l’APK malgré l’absence de Gradle.
Résultat et corrections :Codex a généré et signé l’APK avec les outils locaux. Après deux erreurs d’empaquetage (`d8` et manifeste), il a adapté les entrées et ajouté le `package` requis. J’ai lancé l’application dans mon émulateur et confirmé qu’elle fonctionnait.

Bilan réflexif

POur ce sujet j’ai donc créé le projet Android en Kotlin, avec l’interface dans MainActivity, réalisé la gestion de l’état dans ShoppingViewModel et la sauvegarde dans ShoppingRepository.

Par la suite, j’ai défini une première version avec ajout d’articles, quantité, catégories, cases à cocher, suppression, sauvegarde locale et rappel facultatif.

Ainsi, j’ai ajouté une demande de permission Android au moment d’activer le rappel, sous forme de notification, puis fais sa programmation pour 30 minutes plus tard.

Puis j'ai lancé l’application dans mon émulateur et vérifié son fonctionnement et constater que certaines erreurs ou bug apparaissaient.

J'ai donc fait appel à Codex, puis précisé les points à clarifier sur l’interface et les notifications. Codex m’a apporté une aide à la structure du code Kotlin qui n'était pas propre et à la génération de l’APK de débogage. Puis j'étais perdu sur la présentation du projet, elle m'a donc aidé a préparé le README.md, les instructions d’agent, la fiche de store, une icône au format SVG et PNG.
