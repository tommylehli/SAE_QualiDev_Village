import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import buildings.*;
import charac.Character;
import charac.*;

public class SantaVillage {
    private final int maxArea;
    private final int maxCapacity;
    private final List<Building> buildings;
    private final List<Character> characters;
    private final Santa santa;
    private final Random random;

    public SantaVillage(int maxArea, int maxCapacity, Santa santa) {
        this.maxArea = maxArea;
        this.maxCapacity = maxCapacity;
        this.santa = santa;
        this.buildings = new ArrayList<>();
        this.characters = new ArrayList<>();
        this.random = new Random();
    }

    public List<Building> getBuildings() {
        return buildings;
    }

    public List<Character> getCharacters() {
        return characters;
    }

    public Santa getSanta() {
        return santa;
    }

    public boolean addBuilding(Building building) {
        if (building == null) {
            return false;
        }
        int currentArea = calculateOccupiedArea();
        if (currentArea + building.getArea() > maxArea) {
            System.out.println("Superficie maximale du village atteinte");
            return false;
        }
        buildings.add(building);
        return true;
    }

    public boolean addCharacter(Character character, Building initialBuilding) {
        if (character == null) {
            return false;
        }
        if (characters.size() >= maxCapacity) {
            System.out.println("Capacité d'accueil maximale du village atteinte.");
            return false;
        }
        characters.add(character);
        if (initialBuilding != null && buildings.contains(initialBuilding)) {
            initialBuilding.welcome(character);
        }
        return true;
    }

    public int calculateOccupiedArea() {
        int total = 0;
        for (Building b : buildings) {
            total += b.getArea();
        }
        return total;
    }

    public void displayCharacterCount() {
        System.out.println("Nombre de personnages présents dans le village : " + characters.size());
    }

    public void displayAllBuildingsCharacters() {
        System.out.println("Personnages présents dans tous les bâtiments : ");
        for (Building b : buildings) {
            System.out.println (b.getOccupants());
        }
    }

    public int calculateTotalMagic() {
        int total = 0;
        for (Character c : characters) {
            total += c.getMagic();
        }
        return total;
    }

    public void runBuildingActivities() {
        for (Building b : buildings) {
            b.performAllActivities();
        }
    }

    public void randomlyUpdateCharactersState() {
        if (characters.isEmpty()) {
            return;
        }
        int affectedCount = Math.max(1, random.nextInt(Math.max(2, characters.size() / 2 + 1)));
        for (int i = 0; i < affectedCount; i++) {
            Character c = characters.get(random.nextInt(characters.size()));
            c.randomlyModifyState(random);   //ajouter un random dans la classe Character
        }
    }

    public void randomlyUpdateBuildingsCleanliness() {
        if (buildings.isEmpty()) {
            return;
        }
        Building b = buildings.get(random.nextInt(buildings.size()));
        b.randomlyModifyCleanliness(random);   //ajouter un random dans la classe Building
    }

    public void generateRandomSounds() {
        if (characters.isEmpty()) {
            return;
        }
        Character c = characters.get(random.nextInt(characters.size()));
        c.isNoisy();
    }

    public void triggerPranksterElvesPranks() {
        for (Character c : characters) {
            c.experienceRandomPrank(random);
        }
    }

    public void triggerGrimEncounter(LycanthropeColony colony) {    //Dans la classe des rencontres funèbres ??
        if (characters.isEmpty() || colony == null) {
            return;
        }
        Character target = characters.get(random.nextInt(characters.size()));
        if (target.isVulnerableToGrimEncounter() && colony.hasAvailableLycanthropes()) {
            System.out.println("Rencontre funèbre : " + target.getName() + " est attaqué !");
            characters.remove(target);
            for (Building b : buildings) {
                b.removeCharacter(target);
            }
            for (Character witness : characters) {
                witness.modifyMagic(-15);
            }
        }
    }

    public void inspectBuilding(Scanner scanner) {
        Building b = selectBuilding(scanner, "Quel bâtiment examiner ?");
        if (b != null) {
            b.informations();
        }
    }

    public void requestBuildingMaintenance(Scanner scanner) {
        Building b = selectBuilding(scanner, "Pour quel bâtiment demander l'entretien ?");
        if (b != null) {
            b.maintain();
            System.out.println("Le bâtiment " + b.getName() + " a été entretenu");
        }
    }

    public void transferCharacter(Scanner scanner) {    //à revoir car fait par IA
        if (characters.isEmpty()) {
            System.out.println("Aucun personnage dans le village.");
            return;
        }
        System.out.println("Choisir le personnage à transférer :");
        for (int i = 0; i < characters.size(); i++) {
            System.out.println((i + 1) + ". " + characters.get(i).getName());
        }
        int charIndex = readIndex(scanner, characters.size());
        if (charIndex < 0) {
            return;
        }
        Character c = characters.get(charIndex);

        Building destination = selectBuilding(scanner, "Choisir le bâtiment de destination :");
        if (destination == null) {
            return;
        }

        for (Building b : buildings) {
            b.removeCharacter(c);
        }
        boolean success = destination.welcome(c);
        if (success) {
            c.moveTo(destination);
            System.out.println(c.getName() + " a été transféré vers " + destination.getName() + ".");
        } else {
            System.out.println("Transfert refusé par le bâtiment " + destination.getName() + ".");
        }
    }
}