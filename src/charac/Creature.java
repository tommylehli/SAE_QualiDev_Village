package charac;

import java.util.ArrayList;
import java.util.List;

import buildings.Building;

public class Creature extends Character {
    private static final List<Creature> instances = new ArrayList<>();


    public Creature(String name, Sex sex, int age){
        super(name, sex, age);
        instances.add(this);
    }

    public static void changeMagicAll(int amount, boolean increase) {
        for (Creature cretin : instances) {
            if (increase) cretin.increaseMagic(amount);
            else cretin.decreaseMagic(amount);
        }
    }


    @Override
    public void emitSound(){} //propre a chaque type de humanoïde

    @Override
    public void moveChar(Building building){}

    @Override
    public void restoreChar(){}

}
