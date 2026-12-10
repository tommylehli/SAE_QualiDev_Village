package lycanthrope;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import charac.Lycanthrope;
import charac.Sex;
import misc.SantaVillage;

/**
 * Représente une colonie de lycanthropes regroupant plusieurs meutes proches
 * ainsi que des lycanthropes solitaires, et gère son évolution temporelle.
 */
public class Colony {
    private static final double HUMAN_TRANSFORMATION_CHANCE = 0.15;

    private final String name;
    private final List<Pack> packs;
    private final List<Lycanthrope> solitaries;
    private final Random random;
    private int packCounter;

    /**
     * Crée une nouvelle colonie de lycanthropes.
     *
     * @param name le nom de la colonie
     */
    public Colony(String name) {
        this.name = name;
        this.packs = new ArrayList<>();
        this.solitaries = new ArrayList<>();
        this.random = new Random();
        this.packCounter = 1;
    }

    /**
     * Retourne le nom de la colonie.
     *
     * @return le nom de la colonie
     */
    public String getName() {
        return name;
    }

    /**
     * Retourne une copie de la liste des meutes de la colonie.
     *
     * @return la liste des meutes
     */
    public List<Pack> getPacks() {
        return new ArrayList<>(packs);
    }

    /**
     * Retourne une copie de la liste des lycanthropes solitaires.
     *
     * @return la liste des solitaires
     */
    public List<Lycanthrope> getSolitaries() {
        return new ArrayList<>(solitaries);
    }

    /**
     * Ajoute une meute à la colonie.
     *
     * @param pack la meute à ajouter
     */
    public void addPack(Pack pack) {
        if (pack != null && !packs.contains(pack)) {
            packs.add(pack);
        }
    }

    /**
     * Retire une meute de la colonie.
     *
     * @param pack la meute à retirer
     */
    public void removePack(Pack pack) {
        packs.remove(pack);
    }

    /**
     * Ajoute un lycanthrope solitaire à la colonie.
     *
     * @param lycanthrope le lycanthrope solitaire à ajouter
     */
    public void addSolitary(Lycanthrope lycanthrope) {
        if (lycanthrope != null && !solitaries.contains(lycanthrope)) {
            solitaries.add(lycanthrope);
        }
    }

    /**
     * Retire un lycanthrope solitaire de la colonie.
     *
     * @param lycanthrope le lycanthrope à retirer
     */
    public void removeSolitary(Lycanthrope lycanthrope) {
        solitaries.remove(lycanthrope);
    }

    /**
     * Affiche tous les lycanthropes de toutes les meutes ainsi que les solitaires.
     */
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

    /**
     * Vérifie si au moins un mâle et une femelle solitaires sont réunis pour fonder une meute.
     *
     * @return {@code true} si une nouvelle meute a été créée, {@code false} sinon
     */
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

    /**
     * Lance la reproduction dans toutes les meutes si c'est la saison des amours.
     *
     * @param isMatingSeason {@code true} si c'est la saison des amours
     */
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

    /**
     * Fait évoluer naturellement la hiérarchie de chaque meute (perte de rang et déclaration des omégas).
     */
    public void evolvePackHierarchies() {
        for (Pack pack : packs) {
            pack.decreaseRank();
            pack.declareSufferPain();
        }
        System.out.println("La hiérarchie des meutes a évolué naturellement.");
    }

    /**
     * Fait vieillir aléatoirement un sous-ensemble de lycanthropes de la colonie.
     */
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

    /**
     * Génère des hurlements aléatoires parmi les lycanthropes de la colonie.
     */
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

    /**
     * Transforme aléatoirement certains lycanthropes en humains et gère leur éventuel départ.
     *
     * @param village le village du Père Noël associé
     */
    public void transformRandomLycanthropesToHuman(SantaVillage village) {
        for (Pack pack : new ArrayList<>(packs)) {
            List<Lycanthrope> members = new ArrayList<>(pack.getLycanthropes());
            for (Lycanthrope member : members) {
                if (random.nextDouble() < HUMAN_TRANSFORMATION_CHANCE) {
                    member.transformToHuman(village);
                }
            }
        }

        for (Lycanthrope solitary : new ArrayList<>(solitaries)) {
            if (random.nextDouble() < HUMAN_TRANSFORMATION_CHANCE && solitary.transformToHuman(village)) {
                solitaries.remove(solitary);
            }
        }
    }

    /**
     * Exécute un tour de simulation complet pour la colonie.
     *
     * @param step le numéro du tour
     * @param isMatingSeason {@code true} si c'est la saison des amours
     * @param village le village du Père Noël associé
     */
    public void simulateStep(int step, boolean isMatingSeason, SantaVillage village) {
        System.out.println("\n--- Tour de simulation #" + step + " ---");
        checkAndCreateNewPack();
        handleMatingSeason(isMatingSeason);
        evolvePackHierarchies();
        ageRandomLycanthropes();
        generateRandomHowls();
        transformRandomLycanthropesToHuman(village);
    }

    private List<Lycanthrope> collectAllLycanthropes() {
        List<Lycanthrope> all = new ArrayList<>();
        for (Pack pack : packs) {
            all.addAll(pack.getLycanthropes());
        }
        all.addAll(solitaries);
        return all;
    }
}