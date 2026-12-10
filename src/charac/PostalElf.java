package charac;

public class PostalElf extends Humanoid{

    public PostalElf(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    public void doWork(){
        increaseMagic(10);
        decreaseEnergy(10);
        decreaseHunger(5);
    }

    @Override
    public void emitSound(){
        System.out.println("Yahoo (" + this.getClass() + ")");
    }
}
