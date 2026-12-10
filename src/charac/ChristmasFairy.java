package charac;

import java.awt.datatransfer.SystemFlavorMap;

public class ChristmasFairy extends Humanoid implements FantasticCreature{

    public ChristmasFairy(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public void beFantastic(){
        increaseMagic(20);
        decreaseEnergy(15);
        decreaseHunger(10);
    }

    public void doWork(){
        increaseMagic(10);
        decreaseEnergy(10);
        decreaseHunger(5);
    }

    @Override
    public void emitSound(){
        System.out.println("Yaaa (" + this.getClass() + ")");
    }
}
