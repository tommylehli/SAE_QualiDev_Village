package charac;

public class NorthSpirit extends Creature{

    public NorthSpirit(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    public void beFantastic(){
        increaseMagic(20);
        decreaseEnergy(15);
        decreaseHunger(10);
    }
}
