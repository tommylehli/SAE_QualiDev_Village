package buildings;

import java.util.ArrayList;
import charac.Character;
import charac.*;

public class MagicSchool extends Building {
    public MagicSchool(String name, double area, int capacity, Cleanliness cleanliness) {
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
        return true;
    }

    @Override
    protected void performActivity(Character character) {
        if (character instanceof FantasticCreature fantasticCreature) {
            fantasticCreature.beFantastic();
            System.out.println(character + " peut se comporter librement à l'école de magie " + getName());
        }
        else{
            System.out.println(character + " pratique la magie à l'école de magie " + getName());
        }
        setCleanliness(Cleanliness.MAUVAIS);
    }
}
