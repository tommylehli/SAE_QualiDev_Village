package charac;

public class Lycanthrope extends Creature{

    public Lycanthrope(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    public void beFantastic(){
        increaseMagic(20);
        decreaseEnergy(15);
        decreaseHunger(10);
    }


}
