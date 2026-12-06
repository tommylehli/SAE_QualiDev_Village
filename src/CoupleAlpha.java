import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class CoupleAlpha {
    private Lycanthrope maleAlpha;
    private Lycanthrope femelleAlpha;

    public CoupleAlpha(Lycanthrope maleAlpha, Lycanthrope femelleAlpha) {
        this.maleAlpha = maleAlpha;
        this.femelleAlpha = femelleAlpha;
    }

    public Lycanthrope getMale(){
        return maleAlpha;
    }

    public Lycanthrope getfemelle(){
        return femelleAlpha;
    }

    public void afficherCaracteristiques(){
        System.out.println("Couple Alpha : ");
        System.out.println("MaleAlpha : ");
        maleAlpha.afficherCaracteristiques;  //méthode de la classe Lycanthrope
        System.out.println("FemelleAlpha : ");
        femelleAlpha.afficherCaracteristiques;  //méthode de la classe Lycanthrope
    }

    public List<Lycanthrope> reproduire(Meute meute){
        int nbJeunes = ThreadLocalRandom.current().nextInt(1, 8);
        List<Lycanthrope> portes = new ArrayList<>(nbJeunes);
        for (int i = 0; i < nbJeunes; i++) {
            Lycanthrope.Sex sex = ThreadLocalRandom.current().nextBoolean();
            if (sex == 0){
                Lycanthrope.Sex.MALE;
            }
            else{Lycanthrope.Sex.FEMELLE;}
            int forceInit = Math.max(1, (maleAlpha.getForce() + femelleAlpha.getForce()) / 2);   //getForce : méthode dans la classe Lycanthrope
            int impetuosite = ThreadLocalRandom.current().nextInt(1, 100);
            Lycanthrope jeune = new Lycanthrope(sex, Lycanthrope.Categorie.JEUNE, forceInit, impetuosite);   //à modifier avec la classe Lycanthrope
            meute.ajouter(jeune);
            portes.add(jeune);
        }
        return portes;
    }
}
