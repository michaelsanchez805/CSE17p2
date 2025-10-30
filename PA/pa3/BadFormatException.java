import java.util.InputMismatchException;
/**
 * Custom exception class for handling bad format errors
 */
public class BadFormatException extends InputMismatchException {

    /**
     * Default constructor for BadFormatException
     */
    public BadFormatException(){
        super("Invalid Format.");
    }

    /**
     * Constructor for BadFormatException with a parameter for message
     * @param message the error message
     */
    public BadFormatException(String message) {
        super(message);
    }
}