package buildings;

import java.util.ArrayList;
import charac.Character;

public class CandyShop extends Building {
    public CandyShop(String name, double area, int capacity, Cleanliness cleanliness) {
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
        character.eatFood(null);;
        System.out.println(character + " se restaure dans le " + getName());
        setCleanliness(Cleanliness.MAUVAIS);
    }
}
