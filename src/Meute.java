import java.util.ArrayList;
import java.util.List;

public class Meute {
    private String name;
    private String enclos;
    private CoupleAlpha coupleA;
    private List<Lycanthrope> lycanthropes = new ArrayList<>();
    private int Seuil = -5;
    
    public Meute(String name, String enclos) {
        this.name = name;
        this.enclos = enclos;
    }

    public String getName(){
        return name;
    }

    public String getEnclos(){
        return enclos;
    }

    public CoupleAlpha getCoupleA(){
        return coupleA;
    }

    public List<Lycanthrope> getLycanthropes(){
        return lycanthropes;
    }

    public void afficherCaracteristiques(){
        System.out.println("Meute [%s] à l'enclos [%s] - Effectif : %d%n", name, enclos, lycanthropes.size());
        if (coupleA != null){
            coupleA.afficherCaracteristiques();
        }
    }

    public void afficherLycanthropes(){
        afficherCaracteristiques();
        for (Lycanthrope l : lycanthropes) {
            l.afficherCaracteristiques();    //méthode de la classe Lycanthrope
        }
    }

    public void nouvelleHierarchie(ArrayList<Lycanthrope> newLycanthropes){
        lycanthropes.clear();
        lycanthropes.addAll(newLycanthropes);

        Lycanthrope maleFort = null;
        for (Lycanthrope l : lycanthropes) {
            if(l.getSex() == Lycanthrope.Sex.MALE && l.getCategorie() == Lycanthrope.Categorie.ADULTE) {
                if (maleFort == null || l.getForce() > maleFort.getForce()) {
                    maleFort = l;
                }
            }
        }
        if (maleFort != null) {
            couple(maleFort);
        }
        declarerSouffreDouleur();
    }

    public void couple(Lycanthrope newMaleAlpha) {
        //forme le nouveau couple
    }

    public void lancerReproduction(boolean saisonDesAmours){
        if(saisonDesAmours && coupleA != null){
            coupleA.reproduire(this);
        }
    }

    public void decroitreRang(){
        //perdre un rang 
    }

    public void declarerSouffreDouleur(){
        //identifie les plus faibles lycanthropes
    }

    public void ajouterJeune(Lycanthrope jeune) {
        boolean existeOmega = false;
        for (Lycanthrope l : lycanthropes) {
            if(l.getRang() == RangDomination.OMEGA) {
                existeOmega = true;
                break;
            }
        }
        if(existeOmega){
            jeune.setRang(RangDomination.GAMMA);  //méthode de la classe Lycanthrope
        } else {
            jeune.setRang(RangDomination.OMEGA);
        }
        jeune.rattacherMeute(this);
        lycanthropes.add(jeune);        
    }

    public void ajouter(Lycanthrope l){
        if(!lycanthropes.contains(l)){
            lycanthropes.add(l);
            l.rattacherMeute(this);   //méthode de la classe Lycanthrope
        }
    }

    public void retirer(Lycanthrope l){
        lycanthropes.remove(l);
    }
}
