package misc;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

import buildings.Building;
import buildings.CandyShop;
import buildings.Cleanliness;
import buildings.ClockTower;
import buildings.DormitoryChalet;
import buildings.Enclosure;
import buildings.MagicSchool;
import buildings.Playground;
import buildings.PostOffice;
import buildings.SantaHouse;
import buildings.Storage;
import buildings.ToyShop;
import buildings.WorkShop;
import charac.Character;
import charac.ChristmasFairy;
import charac.Elf;
import charac.LivingSnowman;
import charac.Lycanthrope;
import charac.NorthSpirit;
import charac.PostalElf;
import charac.Reindeer;
import charac.Sex;
import charac.VisitingChild;
import lycanthrope.Colony;
import lycanthrope.FatalEncounter;

/**
 * Contrôleur principal de la simulation reliant le village du Père Noël,
 * la colonie de lycanthropes et le menu interactif du joueur.
 */
public class Simulation {
    //7 personnages * 100 magie max chacun = 700 au total (départ à 0)
    private static final int VICTORY_MAGIC_THRESHOLD = 500;
    private static final int DEFEAT_MAGIC_THRESHOLD = 0;
    private static final int MAX_SANTA_ACTIONS_PER_TURN = 3;
    private static final String[] FOOD_TYPES = {
        "Biscuits", "Chocolat chaud", "Guimauves", "Gruau d'avoine", "Sucres d'orge"
    };

    private final SantaVillage village;
    private final Colony colony;
    private final Scanner scanner;
    private final Random random;
    private volatile boolean gameOver;
    private int turn;

    /**
     * Initialise la simulation avec un village et une colonie.
     *
     * @param village le village du Père Noël
     * @param colony la colonie de lycanthropes
     */
    public Simulation(SantaVillage village, Colony colony) {
        this.village = village;
        this.colony = colony;
        this.scanner = new Scanner(System.in);
        this.random = new Random();
        this.gameOver = false;
        this.turn = 1;
    }

    /**
     * Lance la boucle principale de la simulation jusqu'à la fin de partie.
     */
    public void start() {
        System.out.println("=== Bienvenue dans la simulation du Village du Père Noël ===");
        manual();
        startClockThread();

        while (!gameOver) {
            System.out.println("\n================ TOUR " + turn + " ================");
            runAutomaticActivities();
            triggerRandomEvents();
            santaTurn();
            checkEndConditions();
            turn++;
        }

        closeResources();
    }

    /**
     * Affiche le manuel et les règles du jeu dans la console.
     */
    public void manual() {
        System.out.println("\n--- Manuel d'utilisation ---");
        System.out.println("Objectif : maintenir la magie totale du village > "
                + VICTORY_MAGIC_THRESHOLD + " pour lancer la tournée du Père Noël.");
        System.out.println("Défaite : si la magie totale tombe à " + DEFEAT_MAGIC_THRESHOLD + " ou moins.");
        System.out.println("À chaque tour, vous incarnez le Père Noël avec "
                + MAX_SANTA_ACTIONS_PER_TURN + " actions maximum.\n");
    }

    /**
     * Met fin à la simulation proprement.
     */
    public void quit() {
        System.out.println("Fermeture de la simulation. À bientôt !");
        gameOver = true;
    }

    /**
     * Exécute automatiquement les activités des occupants dans chaque bâtiment.
     */
    public void runAutomaticActivities() {
        System.out.println("[Activités automatiques] Les occupants s'activent dans les bâtiments...");
        village.runBuildingActivities();
        updateLivingSnowmen();
    }

    /**
     * Déclenche les événements aléatoires du village et de la colonie pour le tour courant.
     */
    public void triggerRandomEvents() {
        System.out.println("[Événements aléatoires - Village]");
        village.randomlyUpdateCharactersState();
        village.randomlyUpdateBuildingsCleanliness();
        restockRandomStorage();
        village.generateRandomSounds();
        village.triggerPrank();
        village.randomlyFatalEncounter();

        System.out.println("[Événements aléatoires - Colonie]");
        boolean isMatingSeason = (turn % 3 == 0);
        colony.simulateStep(turn, isMatingSeason, village);
    }

    /**
     * Gère le tour interactif du Père Noël avec un nombre limité d'actions.
     */
    public void santaTurn() {
        int remainingActions = MAX_SANTA_ACTIONS_PER_TURN;

        while (remainingActions > 0 && !gameOver) {
            displaySantaMenu(remainingActions);
            int choice = readInt();

            try {
                validateMenuChoice(choice, 0, 7);
            } catch (VillageException e) {
                System.out.println("Erreur : " + e.getMessage());
                continue;
            }

            switch (choice) {
                case 1:
                    village.inspectBuilding(scanner);
                    remainingActions--;
                    break;
                case 2:
                    colony.displayAllLycanthropes();
                    remainingActions--;
                    break;
                case 3:
                    village.transferCharacter(scanner);
                    remainingActions--;
                    break;
                case 4:
                    village.requestBuildingMaintenance(scanner);
                    remainingActions--;
                    break;
                case 5:
                    manageFoodAndMagic();
                    remainingActions--;
                    break;
                case 6:
                    System.out.println("Magie totale actuelle : " + village.calculateTotalMagic());
                    village.displayCharacterCount();
                    displaySortedMagicAndUniqueCharacters();
                    remainingActions--;
                    break;
                case 7:
                    System.out.println("Fin du tour du Père Noël.");
                    remainingActions = 0;
                    break;
                case 0:
                    quit();
                    break;
                default:
                    System.out.println("Choix invalide, veuillez réessayer.");
            }
        }
    }

    /**
     * Affiche le menu d'actions du Père Noël.
     *
     * @param remainingActions le nombre d'actions restantes pour ce tour
     */
    public void displaySantaMenu(int remainingActions) {
        System.out.println("\n--- Menu du Père Noël (actions restantes : " + remainingActions + ") ---");
        System.out.println("1. Examiner un bâtiment");
        System.out.println("2. Examiner la colonie de lycanthropes");
        System.out.println("3. Transférer un personnage");
        System.out.println("4. Demander l'entretien d'un bâtiment");
        System.out.println("5. Gérer l'alimentation et la magie");
        System.out.println("6. Afficher la magie totale et l'effectif du village");
        System.out.println("7. Terminer le tour");
        System.out.println("0. Quitter la simulation");
        System.out.print("Votre choix : ");
    }

    /**
     * Vérifie les conditions de victoire ou de défaite selon la magie totale du village.
     */
    public void checkEndConditions() {
        if (gameOver) {
            return;
        }
        int totalMagic = village.calculateTotalMagic();
        updateClockTowerMagic(totalMagic);
        System.out.println("Magie totale du village en fin de tour : " + totalMagic);

        if (totalMagic > VICTORY_MAGIC_THRESHOLD) {
            System.out.println("\nVICTOIRE ! La magie dépasse " + VICTORY_MAGIC_THRESHOLD
                    + " : le Père Noël lance sa tournée !");
            gameOver = true;
        } else if (totalMagic <= DEFEAT_MAGIC_THRESHOLD) {
            System.out.println("\nDÉFAITE ! La magie est tombée à "
                    + totalMagic + "...");
            gameOver = true;
        }
    }

    /**
     * Lit un entier valide saisi par l'utilisateur au clavier.
     *
     * @return l'entier saisi
     */
    public int readInt() {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Veuillez entrer un nombre valide : ");
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    /**
     * Ferme les ressources d'entrée à la fin de la simulation.
     */
    public void closeResources() {
        scanner.close();
    }

    private void restockRandomStorage() {
        for (Building b : village.getBuildings()) {
            if (b instanceof Storage) {
                Storage storage = (Storage) b;
                String foodType = FOOD_TYPES[random.nextInt(FOOD_TYPES.length)];
                int qty = 5 + random.nextInt(11);
                if (storage.addFood(foodType, qty)) {
                    System.out.println("Réserve " + storage.getName()
                            + " réapprovisionnée : +" + qty + " " + foodType + ".");
                }
            }
        }
    }

    private void manageFoodAndMagic() {
        if (village.getCharacters().isEmpty()) {
            System.out.println("Aucun personnage à nourrir ou encourager.");
            return;
        }
        System.out.println("1. Distribuer de la nourriture à tous les personnages");
        System.out.println("2. Encourager les personnages (+10 magie chacun)");
        System.out.print("Votre choix : ");
        int subChoice = readInt();

        if (subChoice == 1) {
            Food snack = new Food(1, "Biscuits de Noël", 20);
            for (Character c : village.getCharacters()) {
                c.eatFood(snack);
            }
            System.out.println("Tous les personnages ont reçu des biscuits de Noël.");
        } else if (subChoice == 2) {
            for (Character c : village.getCharacters()) {
                c.increaseMagic(10);
            }
            System.out.println("La magie de Noël des personnages augmente (+10) !");
        } else {
            System.out.println("Action annulée.");
        }
    }

    private void updateLivingSnowmen() {
        for (Building b : village.getBuildings()) {
            for (Character c : new ArrayList<>(b.getOccupants())) {
                if (c instanceof LivingSnowman snowman) {
                    if (!b.getIsOpen()) {
                        if (snowman.isDead()) {
                            System.out.println(snowman.getName()
                                    + " a fondu pour être resté trop longtemps en intérieur !");
                            village.deleteCharacter(snowman);
                        } else {
                            snowman.incrementTurnsInside();
                        }
                    } else {
                        snowman.resetTurnsInside();
                    }
                }
            }
        }
    }

    private void validateMenuChoice(int choice, int min, int max) throws VillageException {
        if (choice < min || choice > max) {
            throw new VillageException("Choix hors limites (" + min + " à " + max + ").");
        }
    }

    private void displaySortedMagicAndUniqueCharacters() {
        Set<Character> uniqueCharacters = new HashSet<>(village.getCharacters());
        VillageUtils.displayCollection(uniqueCharacters, "Personnages uniques (HashSet + Iterator) :");

        List<Character> sorted = VillageUtils.sortCharactersByMagicDesc(village.getCharacters());
        System.out.println("Classement par magie décroissante :");
        for (Character c : sorted) {
            System.out.println("  - " + c.getName() + " : " + c.getMagic() + " magie");
        }
    }

    private void startClockThread() {
        Thread clockThread = new Thread(() -> {
            while (!gameOver) {
                for (Building b : village.getBuildings()) {
                    if (b instanceof ClockTower tower) {
                        tower.setTime(LocalTime.now());
                    }
                }
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }, "ClockTower-Thread");
        clockThread.setDaemon(true);
        clockThread.start();
    }

    private void updateClockTowerMagic(int totalMagic) {
        for (Building b : village.getBuildings()) {
            if (b instanceof ClockTower) {
                ((ClockTower) b).setTotalMagic(totalMagic);
            }
        }
    }

    /**
     * Point d'entrée principal de l'application de simulation.
     *
     * @param args arguments de ligne de commande
     */
    public static void main(String[] args) {
        SantaVillage village = new SantaVillage(2000, 50, Santa.getInstance(), new FatalEncounter());

        SantaHouse santaHouse = new SantaHouse("Maison du Père Noël", 120, 0, Cleanliness.BON);
        ClockTower clockTower = new ClockTower("Tour de l'horloge", 40, 0, Cleanliness.BON, 0);
        WorkShop workshop = new WorkShop("Atelier principal", 200, 15, Cleanliness.BON);
        PostOffice postOffice = new PostOffice("Bureau de poste", 100, 10, Cleanliness.BON);
        DormitoryChalet boysChalet = new DormitoryChalet("Chalet Garçons", 150, 10, Cleanliness.BON, Sex.MALE);
        DormitoryChalet girlsChalet = new DormitoryChalet("Chalet Filles", 150, 10, Cleanliness.BON, Sex.FEMALE);
        CandyShop candyShop = new CandyShop("Confiserie", 80, 12, Cleanliness.BON);
        ToyShop toyShop = new ToyShop("Boutique de jouets", 90, 12, Cleanliness.BON);
        Playground playground = new Playground("Aire de jeux", 180, 15, Cleanliness.BON);
        MagicSchool magicSchool = new MagicSchool("École de magie", 140, 12, Cleanliness.BON);
        Enclosure reindeerEnclosure = new Enclosure("Enclos des Rennes", 200, 8, Cleanliness.BON);
        Storage mainStorage = new Storage("Réserve centrale", 100, 0, Cleanliness.BON, 200, new HashMap<>());
        mainStorage.addFood("Biscuits", 40);

        village.addBuilding(santaHouse);
        village.addBuilding(clockTower);
        village.addBuilding(workshop);
        village.addBuilding(postOffice);
        village.addBuilding(boysChalet);
        village.addBuilding(girlsChalet);
        village.addBuilding(candyShop);
        village.addBuilding(toyShop);
        village.addBuilding(playground);
        village.addBuilding(magicSchool);
        village.addBuilding(reindeerEnclosure);
        village.addBuilding(mainStorage);

        Elf elf = new Elf("Hadjem", Sex.MALE, 120);
        elf.switchMode(); //Active le mode farceur pour que triggerPrank() puisse se déclencher
        village.addCharacter(elf, workshop);
        village.addCharacter(new PostalElf("Nevot", Sex.MALE, 95), postOffice);
        village.addCharacter(new ChristmasFairy("Safa", Sex.FEMALE, 200), magicSchool);
        village.addCharacter(new VisitingChild("Solminihac", Sex.MALE, 8), toyShop);
        village.addCharacter(new Reindeer("Anni", Sex.MALE, 6), reindeerEnclosure);
        village.addCharacter(new LivingSnowman("Risch", Sex.MALE, 2), playground);
        village.addCharacter(new NorthSpirit("Salou", Sex.FEMALE, 300), magicSchool);

        Colony colony = new Colony("Colonie du Nord");
        colony.addSolitary(new Lycanthrope("Mélissa", Sex.FEMALE, 5, Lycanthrope.Category.ADULT, null, 80, 12, null));
        colony.addSolitary(new Lycanthrope("Anna", Sex.FEMALE, 4, Lycanthrope.Category.ADULT, null, 70, 10, null));
        colony.addSolitary(new Lycanthrope("Tommy", Sex.MALE, 7, Lycanthrope.Category.ADULT, null, 60, 8, null));

        Simulation simulation = new Simulation(village, colony);
        simulation.start();
    }
}
