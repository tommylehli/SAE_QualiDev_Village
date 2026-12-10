package buildings;

import java.util.ArrayList;
import charac.Character;
import charac.*;

public class Enclosure extends Building {
    private Class<?> allowedCreatureType;

    public Enclosure(String name, double area, int capacity, Cleanliness cleanliness) {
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
        if (!(character instanceof Creature)) {
            return false;
        }
        if (getOccupants().isEmpty()) {
            allowedCreatureType = null;
        }
        if (allowedCreatureType == null) {
            return true;
        }
        return allowedCreatureType.equals(character.getClass());    }

    @Override
    protected void performActivity(Character character) {
        character.restChar();
        System.out.println(character + " se repose dans l'enclos " + getName());
        setCleanliness(Cleanliness.MAUVAIS);
    }

    @Override
    public boolean welcome(Character character) {
        boolean wasEmpty = getOccupants().isEmpty();
        boolean welcomed = super.welcome(character);
        if (welcomed && wasEmpty && character != null) {
            allowedCreatureType = character.getClass();
        }
        return welcomed;
    }
}
