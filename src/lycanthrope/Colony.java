package lycanthrope;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import charac.Howl;
import charac.HowlType;
import charac.Lycanthrope;
import charac.Sex;

public class Colony {
    private static final int DEFAULT_SIMULATION_STEPS = 6; //tours lancés dans main
    private static final double HUMAN_TRANSFORMATION_CHANCE = 0.15;
    private static final double LEAVE_PACK_CHANCE = 0.50;

    private final String name;
    private final List<Pack> packs;
    private final List<Lycanthrope> solitaries;
    private final Random random;
    private int packCounter;

    public Colony(String name) {
        this.name = name;
        this.packs = new ArrayList<>();
        this.solitaries = new ArrayList<>();
        this.random = new Random();
        this.packCounter = 1;
    }

    public String getName() {
        return name;
    }

    public List<Pack> getPacks() {
        return new ArrayList<>(packs);
    }

    public List<Lycanthrope> getSolitaries() {
        return new ArrayList<>(solitaries);
    }

    public void addPack(Pack pack) {
        if (pack != null && !packs.contains(pack)) {
            packs.add(pack);
        }
    }

    public void removePack(Pack pack) {
        packs.remove(pack);
    }

    public void addSolitary(Lycanthrope lycanthrope) {
        if (lycanthrope != null && !solitaries.contains(lycanthrope)) {
            solitaries.add(lycanthrope);
        }
    }

    public void removeSolitary(Lycanthrope lycanthrope) {
        solitaries.remove(lycanthrope);
    }

    public void displayAllLycanthropes() {
        System.out.println("=== Colonie : " + name + " ===");
        if (packs.isEmpty()) {
            System.out.println("Aucune meute dans la colonie.");
        } else {
            for (Pack pack : packs) {
                pack.displayLycanthropes();
            }
        }

        if (!solitaries.isEmpty()) {
            System.out.println("--- Lycanthropes solitaires (" + solitaries.size() + ") ---");
            for (Lycanthrope solitary : solitaries) {
                System.out.println("- " + solitary.getName()
                        + " (" + solitary.getSex() + ", " + solitary.getAge() + " ans)");
            }
        }
    }

    public boolean checkAndCreateNewPack() {
        Lycanthrope male = null;
        Lycanthrope female = null;

        for (Lycanthrope solitary : solitaries) {
            if (solitary.getSex() == Sex.MALE && male == null) {
                male = solitary;
            } else if (solitary.getSex() == Sex.FEMALE && female == null) {
                female = solitary;
            }
        }

        if (male == null || female == null) {
            return false;
        }

        List<Lycanthrope> founders = new ArrayList<>();
        founders.add(male);
        founders.add(female);
        solitaries.remove(male);
        solitaries.remove(female);

        String packName = "Meute-" + packCounter++;
        Pack newPack = new Pack(packName, "Enclos de " + name);
        newPack.newHierarchy(founders);
        packs.add(newPack);

        System.out.println("Une nouvelle meute (" + packName + ") a été fondée par "
                + male.getName() + " et " + female.getName() + " !");
        return true;
    }

    public void handleMatingSeason(boolean isMatingSeason) {
        if (!isMatingSeason) {
            System.out.println("Ce n'est pas la saison des amours.");
            return;
        }
        System.out.println("Saison des amours : lancement des reproductions !");
        for (Pack pack : packs) {
            pack.initiateReproduction(true);
        }
    }

    public void evolvePackHierarchies() {
        for (Pack pack : packs) {
            pack.decreaseRank();
            pack.declareSufferPain();
        }
        System.out.println("La hiérarchie des meutes a évolué naturellement.");
    }

    public void ageRandomLycanthropes() {
        List<Lycanthrope> all = collectAllLycanthropes();
        if (all.isEmpty()) {
            return;
        }
        int count = 1 + random.nextInt(Math.max(1, all.size() / 2));
        for (int i = 0; i < count; i++) {
            Lycanthrope target = all.get(random.nextInt(all.size()));
            target.setAge(target.getAge() + 1);
            System.out.println(target.getName() + " vieillit (âge : " + target.getAge() + " ans).");
        }
    }

    public void generateRandomHowls() {
        List<Lycanthrope> all = collectAllLycanthropes();
        if (all.isEmpty()) {
            return;
        }
        HowlType[] types = HowlType.values();
        int howlCount = 1 + random.nextInt(Math.min(3, all.size()));
        for (int i = 0; i < howlCount; i++) {
            Lycanthrope emitter = all.get(random.nextInt(all.size()));
            HowlType type = types[random.nextInt(types.length)];
            Howl howl = new Howl(emitter, type);
            howl.displayCharacteristics();
        }
    }

    public void transformRandomLycanthropesToHuman() {
        for (Pack pack : new ArrayList<>(packs)) {
            List<Lycanthrope> members = new ArrayList<>(pack.getLycanthropes());
            for (Lycanthrope member : members) {
                if (random.nextDouble() < HUMAN_TRANSFORMATION_CHANCE) {
                    System.out.println(member.getName() + " se transforme en humain !");
                    if (random.nextDouble() < LEAVE_PACK_CHANCE) {
                        pack.removeL(member);
                        System.out.println(member.getName()
                                + " quitte définitivement la meute " + pack.getName() + ".");
                    }
                }
            }
        }
    }

    public void simulateStep(int step, boolean isMatingSeason) {
        System.out.println("\n--- Tour de simulation #" + step + " ---");
        checkAndCreateNewPack();
        handleMatingSeason(isMatingSeason);
        evolvePackHierarchies();
        ageRandomLycanthropes();
        generateRandomHowls();
        transformRandomLycanthropesToHuman();
    }

    private List<Lycanthrope> collectAllLycanthropes() {
        List<Lycanthrope> all = new ArrayList<>();
        for (Pack pack : packs) {
            all.addAll(pack.getLycanthropes());
        }
        all.addAll(solitaries);
        return all;
    }

    public static void main(String[] args) {
        Colony colony = new Colony("Colonie du Nord");

        colony.addSolitary(new Lycanthrope("Fenrir", Sex.MALE, 5, Lycanthrope.Category.ADULT, null, 80, 12, null));
        colony.addSolitary(new Lycanthrope("Luna", Sex.FEMALE, 4, Lycanthrope.Category.ADULT, null, 70, 10, null));
        colony.addSolitary(new Lycanthrope("Akela", Sex.MALE, 7, Lycanthrope.Category.ADULT, null, 60, 8, null));

        for (int step = 1; step <= DEFAULT_SIMULATION_STEPS; step++) {
            boolean isMatingSeason = (step % 3 == 0);
            colony.simulateStep(step, isMatingSeason);
        }

        System.out.println("\n=== État final de la colonie ===");
        colony.displayAllLycanthropes();
    }
}