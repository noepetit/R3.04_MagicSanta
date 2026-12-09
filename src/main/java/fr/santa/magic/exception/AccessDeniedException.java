package fr.santa.magic.exception;

/**
 * Thrown when a character is not allowed to enter a building.
 */
public class AccessDeniedException extends VillageException{
    /**
     * @param message description of the error
     */
    public AccessDeniedException(String message){
        super(message);
    }
}
