package fr.santa.magic.exception;

/**
 * Thrown when an action would exceed a limit of the village.
 */
public class VillageLimitException extends VillageException{
        /**
         * Creates the exception with the given message.
         *
         * @param message description of the error
         */
        public VillageLimitException(String message) {
            super(message);
        }
}
