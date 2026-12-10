package fr.santa.magic.exception;

/**
 * Thrown when a character is not allowed to enter a building.
 */
public class AccessDeniedException extends VillageException{
    /**
     * Creates the exception with the given message.
     *
     * @param message description of the error
     */
    public AccessDeniedException(String message){
        super(message);
    }
}
