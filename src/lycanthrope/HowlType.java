package lycanthrope;

public enum HowlType {
    PACK_BELONGING("Appartenance à une meute"),
    DOMINATION("Domination"),
    SUBMISSION("Soumission"),
    AGGRESSIVENESS("Agressivité");

    private final String label;

    HowlType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
