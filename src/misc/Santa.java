package misc;
import buildings.Building;
import charac.Character;

public class Santa {
    private static Santa instance;

    private Santa() {
    }

    public static Santa getInstance() {
        if (instance == null) {
            instance = new Santa();
        }
        return instance;
    }

    public void inspectBuilding(Building b) {
        if (b == null) {
            System.out.println("Bâtiment introuvable.");
            return;
        }
        b.informations();
    }

    public boolean requestCleaning(Building b) {
        if (b == null) {
            System.out.println("Bâtiment introuvable.");
            return false;
        }
        return b.maintain();
    }

    public boolean transferCharacter(Character c, Building from, Building to) {
        if (c == null || from == null || to == null || from == to) {
            return false;
        }
        if (!from.getOccupants().contains(c)) {
            return false;
        }
        if (to.welcome(c)) {
            from.getOccupants().remove(c);
            return true;
        }
        System.out.println("Transfert impossible.");
        return false;
    }
}