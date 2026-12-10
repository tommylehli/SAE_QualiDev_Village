package misc;

/**
 * Exception personnalisée levée lors d'une action ou d'un choix invalide dans la simulation.
 */
public class VillageException extends Exception {
    /**
     * Construit une nouvelle exception avec un message explicatif.
     *
     * @param message le message d'erreur
     */
    public VillageException(String message) {
        super(message);
    }
}
