package charac;
import buildings.Building;
import java.util.List;
import java.util.Random;

public non-sealed class Elf extends Humanoid implements FantasticCreature{
    private boolean prankster;

    public Elf(String name, Sex sex, int age){
        super(name, sex, age);
        this.prankster = false;
    }

    public void switchMode(){
        this.prankster = !prankster;
    }

    public boolean isPrankster(){
        return prankster;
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

    @Override
    public void emitSound(){
        System.out.println("Teeheehee (" + this.getClass() + ")");
    }


    private static final String[] PRANKS = {
            "lait magique", "soupe au bas", "papier toilette roulé", "yeux remuants", "tyrolienne"
    };

    public void doPrank(Building building){
        if (!isPrankster()) return;
        Random ran = new Random();
        System.out.println("Un lutin farceur a fait une farce: " + PRANKS[ran.nextInt(PRANKS.length)]);
        List<Character> characters = building.getOccupants();
        for (Character character: characters){
            if (character instanceof Humanoid && character!=this) {Humanoid.changeMagicAll(5, true);}
            else if (character instanceof Creature) {Creature.changeMagicAll(5, false);}
        }
    }
}
