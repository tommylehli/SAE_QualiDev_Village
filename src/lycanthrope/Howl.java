package lycanthrope;

import charac.Lycanthrope;

public class Howl {
    private final Lycanthrope emitter;
    private final HowlType type;
    private final boolean response;

    public Howl(Lycanthrope emitter, HowlType type) {
        this(emitter, type, false);
    }

    public Howl(Lycanthrope emitter, HowlType type, boolean response) {
        if (emitter == null || type == null) {
            throw new IllegalArgumentException("L'émetteur et le type de hurlement ne peuvent pas être nuls.");
        }
        this.emitter = emitter;
        this.type = type;
        this.response = response;
    }

    public Lycanthrope getEmitter() {
        return emitter;
    }

    public HowlType getType() {
        return type;
    }

    public boolean isResponse() {
        return response;
    }

    public void displayCharacteristics() {
        String kind = response ? "Réponse" : "Hurlement initial";
        System.out.println("[" + kind + "] Type : " + type.getLabel()
                + " | Émetteur : " + emitter.getName());
    }

    @Override
    public String toString() {
        return "Hurlement (" + type.getLabel() + ") de " + emitter.getName();
    }
}
