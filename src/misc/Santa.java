package misc;

import buildings.Building;
import charac.Character;

/**
 * Représente le Père Noël unique du village (patron Singleton).
 */
public class Santa {
    private static Santa instance;

    private Santa() {
    }

    /**
     * Retourne l'instance unique du Père Noël.
     *
     * @return l'instance unique de {@code Santa}
     */
    public static Santa getInstance() {
        if (instance == null) {
            instance = new Santa();
        }
        return instance;
    }

    /**
     * Examine un bâtiment en affichant ses caractéristiques et ses occupants.
     *
     * @param b le bâtiment à examiner
     */
    public void inspectBuilding(Building b) {
        if (b == null) {
            System.out.println("Bâtiment introuvable.");
            return;
        }
        b.informations();
    }

    /**
     * Demande l'entretien d'un bâtiment lorsqu'il est sale et vide.
     *
     * @param b le bâtiment à entretenir
     * @return {@code true} si l'entretien a réussi, {@code false} sinon
     */
    public boolean requestCleaning(Building b) {
        if (b == null) {
            System.out.println("Bâtiment introuvable.");
            return false;
        }
        return b.maintain();
    }

    /**
     * Transfère un personnage d'un bâtiment d'origine vers un bâtiment de destination.
     *
     * @param c le personnage à transférer
     * @param from le bâtiment de départ
     * @param to le bâtiment d'arrivée
     * @return {@code true} si le transfert a réussi, {@code false} sinon
     */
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
