package buildings;
import java.util.ArrayList;
import java.util.List;
import charac.Character;
import java.util.Random;

public abstract class Building {
    private String name;
    private double area;
    private int capacity;
    private Cleanliness cleanliness;
    private List<Character> occupants;
    private boolean isOpen;
    private Random random;

    public Building(String name, double area, int capacity, String cleanliness, List<Character> occupants, boolean isOpen){
        this.name = name;
        this.area = area;
        this.capacity = Math.max(0, capacity);
        this.isOpen = isOpen;
        this.cleanliness = valueCleanliness(cleanliness);
        this.occupants = new ArrayList<>();
        if (occupants != null){
            this.occupants.addAll(occupants);
        }
    }

    private Cleanliness valueCleanliness(String value) {
        if (value == null) {
            return Cleanliness.BON;
        }
        return switch (value.trim().toLowerCase()) {
            case "mauvais" -> Cleanliness.MAUVAIS;
            case "correct" -> Cleanliness.CORRECT;
            case "bon" -> Cleanliness.BON;
            default -> Cleanliness.BON;
        };
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public double getArea(){
        return area;
    }

    public void setArea(double area){
        this.area = area;
    }

    public int getCapacity(){
        return capacity;
    }

    public void setCapacity(int capacity){
        this.capacity = Math.max(0, capacity);
    }

    public Cleanliness getCleanliness(){
        return cleanliness;
    }

    public void setCleanliness(Cleanliness cleanliness){
        if(cleanliness != null){
            this.cleanliness = cleanliness;
        }
    }

    public int getNbCharacters(){
        return occupants.size();
    }

    public List<Character> getOccupants(){
        return occupants;
    }

    public void setOccupant(List<Character> occupants){
        this.occupants = new ArrayList<>();
        if (occupants != null){
            this.occupants.addAll(occupants);
        }
    }

    public boolean getIsOpen(){
        return isOpen;
    }

    public void setIsOpen(boolean isOpen){
        this.isOpen = isOpen;
    }

    protected abstract boolean canHost();

    protected abstract boolean canAccept(Character character);

    protected abstract void performActivity(Character character);

    public void informations() {
        System.out.println("Bâtiment : " + name + " (" + getClass().getSimpleName() + ")");
        System.out.println("Superficie : " + area + " m²");
        System.out.println("Capacité d'accueil : " + capacity);
        System.out.println("Propreté : " + cleanliness.getCl());
        System.out.println("En extérieur ? : " + (isOpen ? "Oui" : "Non"));
        System.out.println("Nombre de personnages présents : " + getNbCharacters());

        if (occupants.isEmpty()) {
            System.out.println("Occupants : personne n'est présent");
        } else {
            System.out.println("Occupants : ");
            for (Object occupant : occupants) {
                System.out.println(" - " + occupant.toString());
            }
        }
    }

    public void performAllActivities() {
        for (Character occupant : occupants) {
            performActivity(occupant);
        }
    }

    public boolean welcome(Character character) {
        if (character == null) {
            return false;
        }
        if (!canHost() || getNbCharacters() >= capacity) {
            System.out.println("Impossible d'accueillir " + character + " : capacité maximale atteinte.");
            return false;
        }
        if (!canAccept(character)) {
            System.out.println("Impossible d'accueillir " + character + " : type non autorisé dans " + name);
            return false;
        }

        occupants.add(character);
        performActivity(character);
        return true;
    }

    public boolean removeCharacter(Character character) {
        if (character == null) {
            return false;
        }
        return occupants.remove(character);
    }

    public boolean maintain() {
        if (cleanliness == Cleanliness.BON) {
            System.out.println("Entretien inutile pour " + name);
            return false;
        }
        cleanliness = Cleanliness.BON;
        System.out.println(name + " a été entretenu.");
        return true;
    }

    public boolean randomlyModifyCleanliness(){
        if (this.random == null) {
            this.random = new Random();
        }

        Cleanliness[] values = Cleanliness.values();
        if (values.length <= 1) {
            return false;
        }

        Cleanliness current = this.cleanliness;
        Cleanliness next;
        do {
            next = values[this.random.nextInt(values.length)];
        } while (next == current);

        this.cleanliness = next;
        return true;
    }
}

