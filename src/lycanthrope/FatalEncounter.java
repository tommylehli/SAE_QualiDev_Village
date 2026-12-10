package lycanthrope;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import buildings.Building;
import charac.Character;
import charac.Creature;
import charac.Humanoid;
import charac.Lycanthrope;

/**
 * Gère les rencontres funèbres entre créatures et humanoïdes au sein des bâtiments du village.
 */
public class FatalEncounter {
    private static final double BASE_ATTACK_CHANCE = 0.15;
    private static final double RESTING_BONUS = 0.40;
    private static final double NOISY_BONUS = 0.20;
    private static final double LYCANTHROPE_BONUS = 0.25;
    private static final int WITNESS_MAGIC_PENALTY = 40;
    private static final int CREATURE_HUNGER_GAIN = 30;

    private final Random random;

    /**
     * Initialise le générateur aléatoire des rencontres funèbres.
     */
    public FatalEncounter() {
        this.random = new Random();
    }

    /**
     * Tente de déclencher une rencontre funèbre dans un bâtiment donné.
     *
     * @param building le bâtiment concerné
     * @return {@code true} si une attaque a eu lieu, {@code false} sinon
     */
    public boolean trigger(Building building) {
        if (building == null || building.getOccupants().isEmpty()) {
            return false;
        }

        List<Creature> creatures = new ArrayList<>();
        List<Humanoid> humanoids = new ArrayList<>();

        for (Character c : building.getOccupants()) {
            if (c instanceof Creature) {
                creatures.add((Creature) c);
            } else if (c instanceof Humanoid) {
                humanoids.add((Humanoid) c);
            }
        }

        if (creatures.isEmpty() || humanoids.isEmpty()) {
            return false;
        }

        Creature attacker = creatures.get(random.nextInt(creatures.size()));
        Humanoid victim = humanoids.get(random.nextInt(humanoids.size()));
        boolean isResting = victim.getResting();
        boolean isNoisy = victim.getNoisy();

        if (random.nextDouble() >= computeAttackChance(attacker, isResting, isNoisy)) {
            return false;
        }

        building.getOccupants().remove(victim);
        humanoids.remove(victim);

        attacker.setHunger(attacker.getHunger() + CREATURE_HUNGER_GAIN);

        System.out.println("RENCONTRE FUNÈBRE dans " + building.getName() + " ! "
                + attacker.getName() + " a dévoré " + victim.getName() + " !");

        for (Humanoid witness : humanoids) {
            witness.decreaseMagic(WITNESS_MAGIC_PENALTY);
            System.out.println("  -> " + witness.getName() + " a assisté à la scène ! "
                    + "Magie restante : " + witness.getMagic());
        }

        return true;
    }

    /**
     * Choisit un bâtiment au hasard dans le village et tente d'y déclencher une rencontre funèbre.
     *
     * @param buildings la liste des bâtiments du village
     * @return {@code true} si une attaque a eu lieu, {@code false} sinon
     */
    public boolean triggerRandomInVillage(List<Building> buildings) {
        if (buildings == null || buildings.isEmpty()) {
            return false;
        }

        Building chosen = buildings.get(random.nextInt(buildings.size()));
        return trigger(chosen);
    }

    private double computeAttackChance(Creature attacker, boolean isResting, boolean isNoisy) {
        double chance = BASE_ATTACK_CHANCE;

        if (isResting) {
            chance += RESTING_BONUS;
        }
        if (isNoisy) {
            chance += NOISY_BONUS;
        }

        if (attacker instanceof Lycanthrope) {
            chance += LYCANTHROPE_BONUS;
        }

        return Math.min(chance, 0.95); // max 95% chance d'être mangé
    }
}