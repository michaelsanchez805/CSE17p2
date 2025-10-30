/**
 * Custom exception class to handle illegal transactions
 */
public class IllegalTransactionException extends Exception {
    /**
     * Default constructor for IllegalTransactionException
     */
    public IllegalTransactionException() {
        super("Withdrawal failed. Not enough credit in the account.");
    }
    
    /**
     * Constructor for IllegalTransactionException with a parameter for message
     * @param message the error message
     */
    public IllegalTransactionException(String message) {
        super(message);
    }
}