package buildings;
public enum Cleanliness {
    MAUVAIS("mauvais"), 
    CORRECT("correct"),
    BON("bon");

    private final String cl;

    Cleanliness(String cl) {
        this.cl = cl;
    }

    public String getCl() {
        return cl;
    }
}
