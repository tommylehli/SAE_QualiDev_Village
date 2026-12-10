package charac;

public class VisitingChild extends Humanoid{

    public VisitingChild(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    public void haveFun(){
        increaseMagic(20);
        increaseEnergy(10);
        decreaseHunger(5);
    }

    @Override
    public void emitSound(){
        System.out.println("Waaaaaah (" + this.getClass() + ")");
    }
}
