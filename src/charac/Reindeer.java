package charac;

public class Reindeer extends Creature{

    public Reindeer(String name, Sex sex, int age) {
        super(name, sex, age);
    }

    @Override
    public void emitSound(){
        System.out.println("Neigh (" + this.getClass() + ")");
    }
}
