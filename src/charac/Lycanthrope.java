package charac;
import lycanthrope.Pack;
import misc.Santa;
import misc.SantaVillage;

public class Lycanthrope extends Creature implements FantasticCreature{
    public enum Category {
        JUNIOR(5),
        ADULT(15),
        OLD(30);

        private final int value;

        Category(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }
    }

    private Category category;
    private DominationRank rank;
    private int dominationFactor;
    private int force;
    private int impetuosity;
    private Pack pack;

    public Lycanthrope(String name, Sex sex, int age, Lycanthrope.Category category, DominationRank rank, int force, int impetuosity, Pack pack) {
        super(name, sex, age);
        this.category = category;
        this.rank = rank;
        this.dominationFactor = 0;
        setForce(force);
        setImpetuosity(impetuosity);
        this.pack = pack;
    }

    public Lycanthrope(String name, Sex sex, int age) {
        super(name, sex, age);
        this.category = null;
        this.rank = null;
        this.dominationFactor = 0;
        this.force = 0;
        this.impetuosity = 0;
        this.pack = null;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public DominationRank getRank() {
        return rank;
    }

    public void setRank(DominationRank rank) {
        this.rank = rank;
    }

    public int getDominationFactor() {
        return dominationFactor;
    }

    public void promote() {
        if (rank != null) {
            rank = rank.higherRank();
        }
    }

    public void demote() {
        if (rank != null) {
            rank = rank.lowerRank();
        }
    }

    public void setDominationFactor(int dominationFactor) {
        this.dominationFactor = dominationFactor;
    }

    public void getDominated(){
        this.dominationFactor--;
    }

    public void dominate(){
        this.dominationFactor++;
    }

    public int getForce() {
        return force;
    }

    public void setForce(int force) {
        if (force < this.force)
            this.force = Math.max(force, 0);
        else
            this.force = Math.min(force, 100);
    }

    public int getImpetuosity() {
        return impetuosity;
    }

    public void setImpetuosity(int impetuosity) {
        if (impetuosity < this.impetuosity)
            this.impetuosity = Math.max(impetuosity, 0);
        else
            this.impetuosity = Math.min(impetuosity, 20);
    }

    public int getLevel(){
        int categoryValue = (category != null) ? category.getValue() : 0;
        int rankValue = (rank != null) ? rank.getValue() : 0;

        return categoryValue + this.getForce()/2 + this.getDominationFactor() + rankValue;
    }

    public Pack getPack() {
        return pack;
    }

    public void attachPack(Pack pack) {
        this.pack = pack;
    }

    //pour pack
    public boolean isSolitary() {
        return pack == null;
    }

    public void displayCharacteristics() {
        System.out.println("=== Lycanthrope ===");
        System.out.println("Nom: " + getName());
        System.out.println("Sexe: " + getSex());
        System.out.println("Age: " + getAge());
        System.out.println("Catégorie: " + (category != null ? category : "aucun"));
        System.out.println("Rang: " + (rank != null ? getRank() : "aucun"));
        System.out.println("Force: " + getForce());
        System.out.println("Facteur de domination: " + getDominationFactor());
        System.out.println("Impétuosity: " + getImpetuosity());
        System.out.println("Niveau: " + getLevel());
        System.out.println("Pack: " + (pack != null ? pack.getName() : "solitaire"));
    }

    public boolean transformToHuman(SantaVillage village) {
        System.out.println(getName() + " se transforme en humain !");

        double leaveChance = Math.clamp(getLevel() / 100.0, 0.1, 0.9);

        if (Math.random() < leaveChance) {
            if (pack != null) {
                String packName = pack.getName();
                pack.removeL(this); // Détache le lycanthrope et réorganise la meute si c'était un alpha
                System.out.println(getName() + " quitte définitivement la meute " + packName + ".");
                village.deleteCharacter(this);

            } else {
                System.out.println(getName() + " quitte définitivement la colonie.");
                village.deleteCharacter(this);
            }
            return true;
        }

        System.out.println(getName() + " reste finalement dans sa meute.");
        return false;
    }

    public void attemptDomination(Lycanthrope target) {
        if (target == null || target == this) {
            return;
        }

        if (pack != null && pack.getAlphaCouple() != null
                && pack.getAlphaCouple().getFemaleAlpha() == target) {
            System.out.println(getName() + " ne peut pas dominer la femelle alpha.");
            return;
        }

        if (this.getForce() + this.getImpetuosity() < target.getForce()) {
            System.out.println(getName() + " n'ose pas défier " + target.getName() + ".");
            return;
        }

        boolean targetIsAlphaMale = (pack != null && pack.getAlphaCouple() != null
                && pack.getAlphaCouple().getMaleAlpha() == target);

        if (this.getLevel() > target.getLevel() || target.getRank() == DominationRank.OMEGA) {
            System.out.println(getName() + " domine " + target.getName() + " !");
            this.dominate();
            target.getDominated();

            DominationRank tempRank = this.rank;
            this.setRank(target.getRank());
            target.setRank(tempRank);

            if (targetIsAlphaMale && this.getSex() == Sex.MALE && this.category == Category.ADULT) {
                pack.couple(this);
            }

        } else {
            System.out.println(target.getName() + " se montre agressif envers " + getName() + " !");
            target.getDominated();
        }
    }

    @Override
    public void beFantastic(){
        increaseMagic(20);
        decreaseEnergy(15);
        decreaseHunger(10);
    }

    @Override
    public void emitSound(){
        System.out.println("Awoooo (" + this.getClass() + ")");
    }
}
