package buildings;
import java.util.ArrayList;
import charac.Character;

public class SantaHouse extends Building{

    public SantaHouse(String name, double area, int capacity, Cleanliness cleanliness) {
        super(
            name, 
            area, 
            0, 
            cleanliness != null ? cleanliness.getCl() : "bon",
            new ArrayList<>(),
            false);
    }

    @Override
    protected boolean canHost() {
        return false;
    }

    @Override
    protected boolean canAccept(Character character) {
        return false;
    }

    @Override
    protected void performActivity(Character character) {
        System.out.println("Personne n'entre dans ce batiment");
        setCleanliness(Cleanliness.MAUVAIS);
    }
}
