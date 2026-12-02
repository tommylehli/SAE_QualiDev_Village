package buildings;

import java.util.ArrayList;
import charac.Character;
import charac.*;


public class ToyShop extends Building {
    public ToyShop(String name, double area, int capacity, Cleanliness cleanliness) {
        super(
            name, 
            area, 
            capacity, 
            cleanliness != null ? cleanliness.getCl() : "bon",
            new ArrayList<>(),
            false);
    }

    @Override
    protected boolean canHost() {
        return true;
    }

    @Override
    protected boolean canAccept(Character character) {
        return !(character instanceof Creature);
    }

    @Override
    protected void performActivity(Character character) {
        System.out.println(character + " se divertit dans le magasin à jouet " + getName());
        setCleanliness(Cleanliness.MAUVAIS);
    }
}
