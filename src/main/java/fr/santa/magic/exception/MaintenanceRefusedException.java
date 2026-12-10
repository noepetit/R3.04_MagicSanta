package fr.santa.magic.exception;

/**
 * Thrown when a maintenance action on a building is refused.
 */
public class MaintenanceRefusedException extends VillageException{
    /**
     * Creates the exception with the given message.
     *
     * @param message description of the error
     */
    public MaintenanceRefusedException(String message){
        super(message);
    }
}
