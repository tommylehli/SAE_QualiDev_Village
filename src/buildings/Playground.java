package buildings;
import java.util.ArrayList;
import charac.Character;
import charac.Elf;
import charac.VisitingChild;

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
        if (character instanceof VisitingChild child){
            child.haveFun();
            System.out.println(character + " se divertit dans l'aire de jeux " + getName());

        }
        else if(character instanceof Elf elf){
            elf.haveFun();
            System.out.println(character + " se divertit dans l'aire de jeux " + getName());
        }
        else {
            System.out.println(character + " ne peut pas se divertir dans l'aire de jeux " + getName());
        }
        setCleanliness(Cleanliness.MAUVAIS);
    }
}
