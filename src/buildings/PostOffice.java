package buildings;

import java.util.ArrayList;
import charac.Character;
import charac.*;

public class PostOffice extends Building {
    public PostOffice(String name, double area, int capacity, Cleanliness cleanliness) {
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
        return (character instanceof PostalElf);
    }

    @Override
    protected void performActivity(Character character) {
        System.out.println(character + " travaille dans le " + getName());
        setCleanliness(Cleanliness.MAUVAIS);
    }
}