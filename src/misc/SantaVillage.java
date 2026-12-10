package misc;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import buildings.*;
import charac.Character;
import lycanthrope.FatalEncounter;
import charac.*;

public class SantaVillage {
    private final int maxArea;
    private final int maxCapacity;
    private final List<Building> buildings;
    private final List<Character> characters;
    private final Santa santa;
    private final Random random;
    private final FatalEncounter f;

    public SantaVillage(int maxArea, int maxCapacity, Santa santa, FatalEncounter f) {
        this.maxArea = maxArea;
        this.maxCapacity = maxCapacity;
        this.santa = santa;
        this.buildings = new ArrayList<>();
        this.characters = new ArrayList<>();
        this.random = new Random();
        this.f = f;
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

    public boolean deleteCharacter(Character character){
        if (character == null) {
            return false;
        }

        boolean removedFromVillage = characters.remove(character);
        boolean removedFromBuildings = false;

        for (Building b : buildings) {
            if (b != null && b.getOccupants() != null && b.removeCharacter(character)) {
                removedFromBuildings = true;
            }
        }

        if (removedFromVillage || removedFromBuildings) {
            System.out.println(character.getName() + " a été supprimé du village.");
            return true;
        }

        return false;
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
        b.randomlyModifyCleanliness();
    }

    public void randomlyFatalEncounter(){
        if (characters.isEmpty()) {
            return;
        }
        f.triggerRandomInVillage(buildings);
    }

    public void generateRandomSounds() {
        if (characters.isEmpty()) {
            return;
        }
        Character c = characters.get(random.nextInt(characters.size()));
        c.isNoisy();
    }

    public void triggerPrank() {
        List<Elf> elfPranksters = new ArrayList<>();
        for (Character c : characters) {
            if(c instanceof Elf e && e.isPrankster()) {
                elfPranksters.add(e);
            }
        }
        if (elfPranksters.isEmpty()) {
            return;
        }

        if (this.random == null) {
            this.random = new Random();
        }

        Elf chosenElf = elfPranksters.get(this.random.nextInt(elfPranksters.size()));
        
        Building elfBuilding = null;
        for (Building b : buildings) {
            if (b != null && b.getOccupants() != null && b.getOccupants().contains(chosenElf)) {
                elfBuilding = b;
                break;
            }
        }
        chosenElf.doPrank(elfBuilding);
    }

    private int readIndex(Scanner scanner, int size) {
        if (size <= 0 || !scanner.hasNextInt()) {
            if (scanner.hasNext()) {
                scanner.next();
            }
            System.out.println("Entrée invalide.");
            return -1;
        }
        int choice = scanner.nextInt();
        scanner.nextLine();
        if (choice < 1 || choice > size) {
            System.out.println("Choix hors limites.");
            return -1;
        }
        return choice - 1;
    }

    private Building selectBuilding(Scanner scanner, String prompt) {
        if (buildings.isEmpty()) {
            System.out.println("Aucun bâtiment dans le village.");
            return null;
        }
        System.out.println(prompt);
        for (int i = 0; i < buildings.size(); i++) {
            System.out.println((i + 1) + ". " + buildings.get(i).getName());
        }
        int index = readIndex(scanner, buildings.size());
        if (index < 0) {
            return null;
        }
        return buildings.get(index);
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

    public void transferCharacter(Scanner scanner) {
        if (characters.isEmpty()) {
            System.out.println("Aucun personnage dans le village.");
            return;
        }
        if (buildings.isEmpty()) {
            System.out.println("Aucun bâtiment dans le village.");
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

        Building previousBuilding = null;
        for (Building b : buildings) {
            if (b.removeCharacter(c)) {
                previousBuilding = b;
            }
        }

        if (previousBuilding == destination) {
            destination.welcome(c);
            c.moveChar(destination);
            System.out.println(c.getName() + " est déjà dans " + destination.getName() + ".");
            return;
        }

        boolean success = destination.welcome(c);
        if (success) {
            c.moveChar(destination);
            System.out.println(c.getName() + " a été transféré vers " + destination.getName() + ".");
        } else {
            if (previousBuilding != null) {
                previousBuilding.welcome(c);
                c.moveChar(previousBuilding);
            }
            System.out.println("Transfert refusé par le bâtiment " + destination.getName() + ".");
        }
    }
}