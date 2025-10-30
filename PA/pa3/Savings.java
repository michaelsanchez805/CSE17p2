/**
 * Represents a Savings account, a type of bank account with an interest rate
 */
public class Savings extends BankAccount{
    private double yearlyInterestRate; 

    /**
     * Creates a savings account with a given owner, balance, and interest rate
     * 
     * @param owner the owner of the account
     * @param balance the initial balance
     * @param yInterestRate the yearly interest rate
     */
    public Savings(String owner, double balance, double yInterestRate){
        super(owner, balance);
        yearlyInterestRate = yInterestRate;
    }

    /**
     * Creates a savings account with a given account number, owner, balance, and yearly interest rate
     * 
     * @param number the account number
     * @param owner the owner of the account
     * @param balance the initial balance
     * @param yInterestRate the yearly interest rate 
     */
    public Savings(long number, String owner, double balance, double yInterestRate) throws BadFormatException{
        super(number, owner, balance);
        yearlyInterestRate = yInterestRate;
    }

    /**
     * Accessor method for the amount of yearly interest
     * 
     * @return the yearly interest amount
     */
    public double getYearlyInterest() {
        return ((yearlyInterestRate/100) * getBalance());
    }

    /**
     * Accessor method for the amount of monthly interest, also deposits monthly interest
     * 
     * @return the monthly interest amount
     */
    public double applyMonthlyInterest(){
        double i = (((yearlyInterestRate/12)/100) * getBalance());
        deposit(i);
        return i;
    }

    /**
     * Mutator method for the Yearly interest rate
     * @param y the new yearly interest rate
     */
    public void setYearlyInterest(double y){
        yearlyInterestRate = y;
    }

    /**
     * Returns a string representation of this object
     * @return a string representation of this object
     */
    @Override
    public String toString(){
        return String.format("%-16s%-16d%-31s$%-14.2f%-12.2f",
                             "Savings", getNumber(), getOwner(), getBalance(), yearlyInterestRate);
    }
    /**
     * Returns a string representation of the account for file output
     * 
     * @return a string representation of the account for file output
     */
    @Override
    public String fileString(){
        return String.format("Savings,%d,%s,%.2f,%.2f",
                             getNumber(), getOwner(), getBalance(), yearlyInterestRate);
    }
}