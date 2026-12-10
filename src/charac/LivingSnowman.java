package charac;

public class LivingSnowman extends Creature implements FantasticCreature{
    private int turnsInside;
    public LivingSnowman(String name, Sex sex, int age) {
        super(name, sex, age);
        turnsInside = 0;
    }

    @Override
    public void beFantastic(){
        increaseMagic(20);
        decreaseEnergy(15);
        decreaseHunger(10);
    }

    public void incrementTurnsInside(){
        turnsInside++;
    }

    public void resetTurnsInside(){
        turnsInside = 0;
    }

    public boolean isDead(){
        return (turnsInside>5);
    }

    @Override
    public void emitSound(){
        System.out.println("Brrrrr (" + this.getClass() + ")");
    }

    // Implémenté methode qui vérifie si LivingSnowman reste trop longtemps a l'intérieur
}
