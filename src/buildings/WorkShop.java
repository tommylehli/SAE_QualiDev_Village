package buildings;

import java.util.ArrayList;
import charac.Character;
import charac.*;

public class WorkShop extends Building{
    public WorkShop(String name, double area, int capacity, Cleanliness cleanliness) {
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
        if(character instanceof Elf || character instanceof ChristmasFairy){
            return true;
        }
        else {
            return false;
        }
    }*

    @Override
    protected void performActivity(Character character) {
        System.out.println(character + " fabrique des jouets dans l'atelier " + getName());
        setCleanliness(Cleanliness.MAUVAIS);
    }
}
