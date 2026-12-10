# Simulation du Village du Père Noël & Colonie de Lycanthropes

Projet réalisé en trinôme dans le cadre du module **Qualité de développement** (BUT2 Informatique - IUT d'Aix-Marseille, S3).

L'application modélise deux univers interconnectés en Java :
1. **Le Village du Père Noël (TD3)** : gestion de personnages (humanoïdes et créatures), de bâtiments aux règles spécifiques, de réserves de nourriture, de farces, de rencontres funèbres et des actions du Père Noël.
2. **La Colonie de Lycanthropes (TD4)** : gestion de meutes hiérarchisées ($\alpha \rightarrow \omega$), couple $\alpha$, reproduction, hurlements, vieillissement et transformation en humain.

---

## Équipe

- **BOIN Anna**
- **BULUT Mélissa**
- **LI Tommy**

**Dépôt GitHub :** https://github.com/tommylehli/SAE_QualiDev_Village  
**Historique des prompts IA (Notion) :** https://rebel-laugh-39b.notion.site/Historique-des-prompts-4328d477815280b79a19fb80734723d1

---

## Architecture du projet

Le projet suit la convention **code et identifiants en anglais / affichage console en français** et est organisé sous `src/` :

- `charac` : hiérarchie des personnages (`Character`, `Humanoid`, `Creature`, `Elf`, `PostalElf`, `ChristmasFairy`, `VisitingChild`, `Reindeer`, `LivingSnowman`, `NorthSpirit`, `Lycanthrope`), interface scellée `FantasticCreature`, énumérations `Sex` et `DominationRank`.
- `buildings` : classe abstraite `Building` et ses spécialisations (`SantaHouse`, `ClockTower`, `WorkShop`, `PostOffice`, `DormitoryChalet`, `CandyShop`, `ToyShop`, `Playground`, `MagicSchool`, `Enclosure`, `Storage`), énumération `Cleanliness`.
- `lycanthrope` : gestion de la colonie et des meutes (`Colony`, `Pack`, `AlphaCouple`, `Howl`, `HowlType`, `FatalEncounter`).
- `misc` : orchestration globale (`Simulation`, `SantaVillage`, `Santa`, `Food`, `VillageException`, `VillageUtils`).
- `tests` : tests unitaires JUnit 5 (`VillageTests`).
- `doc/` : documentation HTML générée par la Javadoc.

---

## Prérequis & Lancement

- **Java** : JDK 17+ (testé avec Java 25)
- **IDE** : Projet compatible **Eclipse** (`.project` et `.classpath` inclus) ou IntelliJ / VS Code

### Depuis Eclipse
1. Importer le projet via **File > Import > General > Existing Projects into Workspace**.
2. Ouvrir `src/misc/Simulation.java`.
3. Faire un clic droit → **Run As > Java Application**.

### Lancer les tests unitaires
Ouvrir `src/tests/VillageTests.java` → clic droit → **Run As > JUnit Test**.

---

## Règles de la simulation

À chaque tour de jeu :
1. **Activités automatiques** : les occupants effectuent les actions propres à leur bâtiment (et les bonshommes de neige fondent s'ils restent trop longtemps en intérieur).
2. **Événements aléatoires (Village)** : variation de faim/fatigue/bruit, dégradation de la propreté, réapprovisionnement des réserves (`Storage`), farces de lutins et rencontres funèbres (`FatalEncounter`).
3. **Événements aléatoires (Colonie)** : création de meutes si un mâle et une femelle solitaires sont réunis, saison des amours, évolution naturelle de la hiérarchie, vieillissement, hurlements et transformations en humain.
4. **Tour du Père Noël** : le joueur dispose de **3 actions par tour** via le menu console.
5. **Conditions de fin** :
   - **Victoire** : la magie totale du village dépasse **500** → le Père Noël lance sa tournée !
   - **Défaite** : la magie totale tombe à **0** ou moins.

---

## Répartition du travail

- **Anna BOIN** : bâtiments (`buildings`), `Pack`, `AlphaCouple`, `SantaVillage`, étude de conception & clôture.
- **Mélissa BULUT** : `Santa` (Singleton), `FatalEncounter`, `Howl` / `HowlType`, `Colony`, `Simulation`, `VillageException`, `VillageUtils`, `VillageTests`, Javadoc, manuel d'utilisation & Notion.
- **Tommy LI** : personnages (`charac`), `Lycanthrope`, `DominationRank`, interface scellée `FantasticCreature`, intégration et correction de bugs.

---

## Sources & Outils

- Sujets de TD3, TD4 et Projet Qualité de développement — Mickaël Martin Nevot ([mickael-martin-nevot.com](https://www.mickael-martin-nevot.com/))
- Refactoring Guru — Design Patterns : [refactoring.guru](https://refactoring.guru/design-patterns)
- Documentation officielle Java (Oracle) & JUnit 5
- Suivi complet de l'utilisation des IA : https://rebel-laugh-39b.notion.site/Historique-des-prompts-4328d477815280b79a19fb80734723d1
