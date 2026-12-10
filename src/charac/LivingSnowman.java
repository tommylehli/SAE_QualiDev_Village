package charac;

public class LivingSnowman extends Creature implements FantasticCreature{

    public LivingSnowman(String name, Sex sex, int age) {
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
        System.out.println("Brrrrr (" + this.getClass() + ")");
    }

    // Implémenté methode qui vérifie si LivingSnowman reste trop longtemps a l'intérieur
}
