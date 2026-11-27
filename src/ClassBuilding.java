java.util.ArrayList

public class ClassBuilding {
    String name = ""
    double area = 0;
    int capacity = 0;
    String cleanliness = "";
    int nbPersonnages = 0;
    ArrayList occupants = [];
    boolean isOpen = true;

    public ClassBuilding(String name, double area, int capacity, String cleanliness, 
                            int nbCharacters, ArrayList occupants, boolean isOpen){
        this.name = name;
        this.area = area;
        this.capacity = capacity;
        this.cleanliness = cleanliness;
        this.nbCharacters = nbCharacters;
        this.occupants = occupants;
        this.isOpen = isOpen;
    }

    public String getName(){
        return name;
    }

    public String setName(String name){
        this.name = name;
    }

    public double getArea(){
        return area;
    }

    public double setArea(double area){
        this.area = area;
    }

    public int getCapacity(){
        return capacity;
    }

    public int setCapacity(int capacity){
        this.capacity = capacity;
    }

    public String getCleanliness(){
        return cleanliness;
    }

    public String setCleanliness(String cleanliness){
        if cleanliness in ["mauvais", "correct", "bon"]{
            this.cleanliness = cleanliness;
        }
    }

    public String getNbCharacters(){
        return nbCharacters;
    }

    public String setNbCharacters(int nbCharacters){
        this.nbCharacters = nbCharacters;
    }

    public ArrayList getOccupants(){
        return occupants;
    }

    public String setOccupant(ArrayList occupants){
        this.occupants = occupants;
    }

    public boolean getIsOpen(){
        return isOpen;
    }

    public boolean setIsOpen(boolean isOpen){
        this.isOpen = isOpen;
    }
}
