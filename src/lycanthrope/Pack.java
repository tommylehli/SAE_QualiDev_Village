package lycanthrope;
import java.util.ArrayList;
import java.util.List;

import charac.DominationRank;
import charac.Lycanthrope;
import charac.Sex;

public class Pack {
    private String name;
    private String enclosure;
    private AlphaCouple alphaCouple;
    private List<Lycanthrope> lycanthropes = new ArrayList<>();
    private int dominationFactorThreshold = -5;
    
    public Pack(String name, String enclosure) {
        this.name = name;
        this.enclosure = enclosure;
    }

    public String getName(){
        return name;
    }

    public String getEnclosure(){
        return enclosure;
    }

    public AlphaCouple getAlphaCouple(){
        return alphaCouple;
    }

    public List<Lycanthrope> getLycanthropes(){
        return lycanthropes;
    }

    public void displayCharacteristics(){
        System.out.printf("Meute [%s] à l'enclos [%s] - Effectif : %d%n", name, enclosure, lycanthropes.size());
        if (alphaCouple != null){
            alphaCouple.displayCharacteristics();
        }
    }

    public void displayLycanthropes(){
        displayCharacteristics();
        for (Lycanthrope l : lycanthropes) {
            l.displayCharacteristics();
        }
    }

    public void newHierarchy(List<Lycanthrope> candidates){
        lycanthropes.clear();
        lycanthropes.addAll(candidates);
        for (Lycanthrope l : lycanthropes) {
            l.attachPack(this);
        }

        Lycanthrope strongestMale = null;
        for (Lycanthrope l : lycanthropes) {
            if(l.getSex() == Sex.MALE && l.getCategory() == Lycanthrope.Category.ADULT) {
                if (strongestMale == null || l.getForce() > strongestMale.getForce()) {
                    strongestMale = l;
                }
            }
        }
        if (strongestMale != null) {
            couple(strongestMale);
        }
        declareSufferPain();
    }

    public void couple(Lycanthrope newMaleAlpha) {
        Lycanthrope previousMale = (alphaCouple != null) ? alphaCouple.getMaleAlpha() : null;
        Lycanthrope previousFemale = (alphaCouple != null) ? alphaCouple.getFemaleAlpha() : null;
        DominationRank previousMaleRank = (previousMale != null) ? previousMale.getRank() : null;

        Lycanthrope bestFemale = null;
        for (Lycanthrope l : lycanthropes) {
            if (l.getSex() == Sex.FEMALE && l.getCategory() == Lycanthrope.Category.ADULT) {
                if (bestFemale == null || l.getLevel() > bestFemale.getLevel()) {
                    bestFemale = l;
                }
            }
        }

        if (bestFemale == null) {
            bestFemale = previousFemale;
        }

        if (previousFemale != null && previousFemale != bestFemale && previousMaleRank != null) {
            previousFemale.setRank(previousMaleRank);
        }

        if (newMaleAlpha != null && bestFemale != null) {
            newMaleAlpha.setRank(DominationRank.ALPHA);
            bestFemale.setRank(DominationRank.ALPHA);
            this.alphaCouple = new AlphaCouple(newMaleAlpha, bestFemale);
        }
    }

    public void initiateReproduction(boolean matingSeason){
        if(matingSeason && alphaCouple != null){
            alphaCouple.reproduce(this);
        }
    }

    public void decreaseRank(){
        for (Lycanthrope l : lycanthropes) {
            DominationRank currentRank = l.getRank();
            if (l.getDominationFactor() < dominationFactorThreshold && currentRank != null && currentRank != DominationRank.OMEGA) {
                int sameSexSameRankCount = 0;
                for (Lycanthrope other : lycanthropes) {
                    if (other.getSex() == l.getSex() && other.getRank() == currentRank) {
                        sameSexSameRankCount++;
                    }
                }
                if (sameSexSameRankCount > 1) {
                    l.setRank(currentRank.lowerRank());
                }
            }
        } 
    }

    public void declareSufferPain(){
        int sumForce = 0;
        int adultCount = 0;

        for (Lycanthrope l : lycanthropes) {
            if (l.getCategory() == Lycanthrope.Category.ADULT) {
                sumForce += l.getForce();
                adultCount++;
            }
        }

        if (adultCount == 0) {
            return;
        }

        double averageForce = (double) sumForce / adultCount;
        for (Lycanthrope l : lycanthropes) {
            if (l.getCategory() == Lycanthrope.Category.ADULT && l.getForce() < averageForce) {
                l.setRank(DominationRank.OMEGA);
            }
        }
    }

    public void addJunior(Lycanthrope junior) {
        boolean hasBeta = false;
        for (Lycanthrope l : lycanthropes) {
            if(l.getRank() == DominationRank.BETA) {
                hasBeta = true;
                break;
            }
        }
        if(hasBeta){
            junior.setRank(DominationRank.GAMMA);
        }
        junior.attachPack(this);
        lycanthropes.add(junior);        
    }

    public void addL(Lycanthrope l){
        if(!lycanthropes.contains(l)){
            lycanthropes.add(l);
            l.attachPack(this);
        }
    }

    public void removeL(Lycanthrope l){
        lycanthropes.remove(l);
        l.attachPack(null);
        if (alphaCouple != null && (alphaCouple.getMaleAlpha() == l || alphaCouple.getFemaleAlpha() == l)) {
            alphaCouple = null;
            newHierarchy(new ArrayList<>(lycanthropes));
        }
    }
}
