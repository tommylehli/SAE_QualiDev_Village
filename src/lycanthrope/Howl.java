package lycanthrope;

import charac.Lycanthrope;

/**
 * Représente un hurlement émis par un lycanthrope pour communiquer avec les autres.
 */
public class Howl {
    private final Lycanthrope emitter;
    private final HowlType type;
    private final boolean response;

    /**
     * Crée un hurlement initial (qui n'est pas une réponse).
     *
     * @param emitter le lycanthrope qui émet le hurlement
     * @param type le type de hurlement
     */
    public Howl(Lycanthrope emitter, HowlType type) {
        this(emitter, type, false);
    }

    /**
     * Crée un hurlement en précisant s'il s'agit d'une réponse.
     *
     * @param emitter le lycanthrope qui émet le hurlement
     * @param type le type de hurlement
     * @param response {@code true} s'il s'agit d'une réponse, {@code false} sinon
     */
    public Howl(Lycanthrope emitter, HowlType type, boolean response) {
        if (emitter == null || type == null) {
            throw new IllegalArgumentException("L'émetteur et le type de hurlement ne peuvent pas être nuls.");
        }
        this.emitter = emitter;
        this.type = type;
        this.response = response;
    }

    /**
     * Retourne le lycanthrope émetteur du hurlement.
     *
     * @return l'émetteur du hurlement
     */
    public Lycanthrope getEmitter() {
        return emitter;
    }

    /**
     * Retourne le type de ce hurlement.
     *
     * @return le type du hurlement
     */
    public HowlType getType() {
        return type;
    }

    /**
     * Indique si ce hurlement est une réponse à un autre hurlement.
     *
     * @return {@code true} si c'est une réponse, {@code false} sinon
     */
    public boolean isResponse() {
        return response;
    }

    /**
     * Affiche dans la console les caractéristiques de ce hurlement.
     */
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
