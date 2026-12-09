package charac;

import java.util.ArrayList;
import java.util.List;
import buildings.*;


public class Humanoid extends Character {
    private static final List<Humanoid> instances = new ArrayList<>();

    public Humanoid(String name, Sex sex, int age) {
        super(name, sex, age);
        instances.add(this);
    }

    public static void changeMagicAll(int amount, boolean increase) {
        for (Humanoid human : instances) {
            if (increase) human.increaseMagic(amount);
            else human.decreaseMagic(amount);
        }
    }

    @Override
    public void emitSound() {
    } //propre a chaque type de humanoïde

    @Override
    public void moveChar(Building building) {
    }

    @Override
    public void restoreChar() {
    }

}
