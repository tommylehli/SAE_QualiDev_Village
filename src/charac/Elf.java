package charac;

public class Elf extends Humanoid implements FantasticCreature{
    private boolean isPrankster;

    public Elf(String name, Sex sex, int age){
        super(name, sex, age);
        this.isPrankster = false;
    }

    public void switchMode(){
        this.isPrankster = !isPrankster;
    }

    public void haveFun(){
        increaseMagic(10);
        increaseEnergy(10);
        decreaseHunger(5);
    }

    public void doWork(){
        increaseMagic(10);
        decreaseEnergy(10);
        decreaseHunger(5);
    }

    @Override
    public void beFantastic(){
        increaseMagic(20);
        decreaseEnergy(15);
        decreaseHunger(10);
    }

    public void doPrank(String prankName){
        if (!isPrankster) return;
        System.out.println("Un lutin farceur a fait une farce: " + prankName);
        // À changer, qu'augmenter les humains qui ne sont pas au travail
        Humanoid.changeMagicAll(5, true);
        Creature.changeMagicAll(5, false);
    }
}
