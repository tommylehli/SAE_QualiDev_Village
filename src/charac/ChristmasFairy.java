package charac;

public class ChristmasFairy extends Humanoid {

    public ChristmasFairy(String name, Sex sex, int age) {
        super(name, sex, age);
    }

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
}
