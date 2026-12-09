package fr.santa.magic.exception;

/**
 * Thrown when a character tries to enter a building that has reached its capacity.
 */
public class BuildingFullException extends VillageException {
    /**
     * @param message description of the error
     */
    public BuildingFullException(String message){
        super(message);
    }
}
