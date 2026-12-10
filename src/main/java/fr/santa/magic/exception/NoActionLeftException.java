package fr.santa.magic.exception;

/**
 * Thrown when Santa has no action left for the current turn.
 */
public class NoActionLeftException extends VillageException{
    /**
     * Creates the exception with the given message.
     *
     * @param message description of the error
     */
    public NoActionLeftException(String message){
        super(message);
    }
}
