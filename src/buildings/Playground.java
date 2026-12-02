package buildings;
import java.util.ArrayList;
import charac.Character;

public class Playground extends Building{

    public Playground(String name, double area, int capacity, Cleanliness cleanliness) {
        super(
            name, 
            area, 
            capacity, 
            cleanliness != null ? cleanliness.getCl() : "bon",
            new ArrayList<>(),
            true);
    }

    @Override
    protected boolean canHost() {
        return true;
    }

    @Override
    protected boolean canAccept(Character character) {
        return true;
    }

    @Override
    protected void performActivity(Character character) {
        System.out.println(character + " se divertit dans l'aire de jeux " + getName());
        setCleanliness(Cleanliness.MAUVAIS);
    }
}
