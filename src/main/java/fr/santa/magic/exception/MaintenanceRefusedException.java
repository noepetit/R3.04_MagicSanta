package fr.santa.magic.exception;

/**
 * Thrown when a maintenance action on a building is refused.
 */
public class MaintenanceRefusedException extends VillageException{
    /**
     * @param message description of the error
     */
    public MaintenanceRefusedException(String message){
        super(message);
    }
}
