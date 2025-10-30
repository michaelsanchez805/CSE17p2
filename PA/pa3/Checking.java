/**
 * Represents a checking account, a type of Bank Account
 */
public class Checking extends BankAccount{
    /**
     * Creates a checking account with a given owner and balance
     * 
     * @param owner the owner of the account
     * @param balance the initial balance
     */
    public Checking(String owner, double balance){
        super(owner, balance);
    }

    /**
     * Creates a checking account with a given account number, owner, and balance that throws a BadFormatException if the account number is not 10 digits
     * @param number the account number
     * @param owner the owner of the account
     * @param balance the initial balance
     * @throws BadFormatException if the account number is not 10 digits
     */
    public Checking(long number, String owner, double balance) throws BadFormatException{
        super(number, owner, balance);
    }

    /**
     * Returns a string representation of the checking account
     * 
     * @return a string representation of the checking account
     */
    @Override
    public String toString(){
        return String.format("%-16s%-16d%-31s$%-14.2f",
                             "Checking", getNumber(), getOwner(), getBalance());
    }

    /**
     * Returns a string representation of the account for file output
     * 
     * @return a string representation of the account for file output
     */
    @Override
    public String fileString(){
        return String.format("Checking,%d,%s,%.2f",
                             getNumber(), getOwner(), getBalance());
    }
}