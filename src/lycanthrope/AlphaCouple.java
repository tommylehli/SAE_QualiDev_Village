package lycanthrope;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import charac.Lycanthrope;
import charac.Sex;

public class AlphaCouple {
    private Lycanthrope maleAlpha;
    private Lycanthrope femaleAlpha;

    public AlphaCouple(Lycanthrope maleAlpha, Lycanthrope femaleAlpha) {
        this.maleAlpha = maleAlpha;
        this.femaleAlpha = femaleAlpha;
    }

    public Lycanthrope getMaleAlpha(){
        return maleAlpha;
    }

    public Lycanthrope getFemaleAlpha(){
        return femaleAlpha;
    }

    public void displayCharacteristics(){
        System.out.println("Alpha Couple : ");
        if (maleAlpha != null) {
            System.out.println("Male Alpha:");
            maleAlpha.displayCharacteristics();   //méthode de la classe Lycanthrope
        }
        if (femaleAlpha != null) {
            System.out.println("Female Alpha:");
            femaleAlpha.displayCharacteristics();   //méthode de la classe Lycanthrope
        }  
    }

    public List<Lycanthrope> reproduce(){
        Pack pack = maleAlpha.getPack();
        if (maleAlpha == null || femaleAlpha == null || pack == null) {
            return new ArrayList<>();
        }

        int nbJuniors = ThreadLocalRandom.current().nextInt(1, 8); // 1 to 7
        List<Lycanthrope> offspring = new ArrayList<>(nbJuniors);

        for (int i = 0; i < nbJuniors; i++) {
            Sex sex = ThreadLocalRandom.current().nextBoolean() ? Sex.MALE : Sex.FEMALE;
            int initForce = Math.max(1, (maleAlpha.getForce() + femaleAlpha.getForce()) / 2);
            int impetuosity = ThreadLocalRandom.current().nextInt(1, 21);
            Lycanthrope junior = new Lycanthrope("", sex, 1, Lycanthrope.Category.JUNIOR, charac.DominationRank.BETA, initForce, impetuosity, pack);
            pack.addJunior(junior);
            offspring.add(junior);
        }
        return offspring;
    }
}
