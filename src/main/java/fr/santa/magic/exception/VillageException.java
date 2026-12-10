package fr.santa.magic.exception;

/**
 * Base exception for every error raised by a village rule.
 */
public class VillageException extends Exception{
    /**
     * Creates the exception with the given message.
     *
     * @param message description of the error
     */
    public VillageException(String message){
        super(message);
    }
}
