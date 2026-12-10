package lycanthrope;

/**
 * Représente les différents types de hurlements qu'un lycanthrope peut émettre.
 */
public enum HowlType {
    PACK_BELONGING("Appartenance à une meute"),
    DOMINATION("Domination"),
    SUBMISSION("Soumission"),
    AGGRESSIVENESS("Agressivité");

    private final String label;

    HowlType(String label) {
        this.label = label;
    }

    /**
     * Retourne le libellé en français correspondant au type de hurlement.
     *
     * @return le libellé du hurlement
     */
    public String getLabel() {
        return label;
    }
}
