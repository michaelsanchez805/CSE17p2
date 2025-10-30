/**
 * Abstract class representing a generic bank account
 */
public abstract class BankAccount implements Closeable, Comparable<BankAccount> {
    private long number; 
    private String owner;
    protected double balance;
    private static long nextNumber = 1111111111; 
    /**
     * Creates a new bank account with a given owner and balance
     * 
     * @param owner the owner of the account
     * @param balance the initial balance of the account
     */
    public BankAccount(String owner, double balance){
        this.owner = owner;
        this.balance = balance;
        number = nextNumber++;
    }

    /**
     * Creates a new bank account with a given account number, owner, and balance
     * 
     * @param number the account number
     * @param owner the owner of the account
     * @param balance the initial balance of the account
     */
    public BankAccount(long number, String owner, double balance) throws BadFormatException{
        if(!String.valueOf(number).matches("\\d{10}")){
            throw new BadFormatException("Invalid account number ( " + number + " ), must have 10 digits");
        }
        this.number = number; 
        this.owner = owner; 
        this.balance = balance;
    }

    /**
     * Gets the account number of this bank account.
     * @return the account number
     */
    public long getNumber(){
        return number; 
    }

    /**
     * Gets the owner of this bank account.
     * @return the owner of the account
     */
    public String getOwner(){
        return owner; 
    }

    /**
     * Gets the balance of this bank account.
     * @return the balance of the account
     */
    public double getBalance(){
        return balance; 
    }

    /**
     * Sets the account number of this bank account.
     * @param n the new account number
     */
    public void setNumber(long n){
        number = n;
    }

    /**
     * Sets the owner of this bank account.
     * @param o the new owner of the account
     */
    public void setOwner(String o){
        owner = o; 
    }

    /**
     * Deposits a given amount into this bank account.
     * @param amount the amount to deposit
     */
    public void deposit(double amount){
        balance += amount;
    }

    /**
     * Attempts to withdraw a given amount from the balance and tells if the operation was done
     * @param amount amount to withdraw
     */
    public void withdraw(double amount) throws IllegalTransactionException{
        if(amount < balance){
            balance -= amount;
        } else {
            throw new IllegalTransactionException("Withdrawal failed. Not enough credit in the account.");
        }
    }

    /**
     * Returns a string representation of this bank account
     * @return a string representation of the account
     */
    public String toString(){
        return String.format("%-10d\t%-30s\t$%-10.2f",
                         number, owner, balance); 
    }
    /**
     * Returns a string representation of this bank account for file output
     * @return a string representation of the account for file output
     */
    public String fileString(){
        return String.format("%d,%s,%.2f",
                         number, owner, balance);
    }

    /**
     * Compares this bank account to another(using balance)
     * @param ba The bank account to compare it to  
     */
    @Override
    public int compareTo(BankAccount ba) {
        return Double.compare(this.balance, ba.balance);
    }

    /**
     * True if the account can be closed (balance less than or equal to $100)
     * @return true if the account can be closed, false otherwise
     */
    public boolean isCloseable() {
        return balance <= 100f;
    }
}