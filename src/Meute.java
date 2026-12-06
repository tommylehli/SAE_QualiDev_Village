import java.util.Collection;

public class Meute {
    private int id;
    private String name;
    private String enclos;
    private CoupleAlpha coupleA;
    private Collection<Lycanthrope> lycanthropes;
    
    public Meute(int id, String name, String enclos, CoupleAlpha coupleA, Collection<Lycanthrope> lycanthropes) {
        this.id = id;
        this.name = name;
        this.enclos = enclos;
        this.coupleA = coupleA;
        this.lycanthropes = lycanthropes;
    }

    public void afficherCaracteristiques(){
        //afficher celle de la meute
    }

    public void afficherLycanthropes(){
        //afficher les membres de la meute
    }

    public void nouvelleHierarchie(Collection<Lycanthrope> lycanthropes){
        //initialise les rangs
    }

    public void couple(Lycanthrope newMaleAlpha) {
        //forme le nouveau couple
    }

    public void lancerReproduction(){
        //lancer la reproduction du couple
    }

    public void decroitreRang(){
        //perdre un rang 
    }

    public void declarerSouffreDouleur(){
        //identifie les plus faibles lycanthropes
    }

    public void ajouter(){
        //ajouter des membres
    }

    public void retirer(){
        //retirer des membres
    }
}
