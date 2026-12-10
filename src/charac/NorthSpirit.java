package charac;

public non-sealed class NorthSpirit extends Creature implements FantasticCreature{

    public NorthSpirit(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public void beFantastic(){
        increaseMagic(20);
        decreaseEnergy(15);
        decreaseHunger(10);
    }

    @Override
    public void emitSound(){
        System.out.println("Yippee (" + this.getClass() + ")");
    }
}
