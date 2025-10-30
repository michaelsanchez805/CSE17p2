/**
 * Represents an investment, a type of Bank Account with a type
 */
public class Investment extends BankAccount{
    private String type; 

    /**
     * Constructor for an investment with a given owner, balance, and type
     * @param owner the account owner's name
     * @param balance the initial balance
     * @param type the type of investment
     */
    public Investment(String owner, double balance, String type) throws BadFormatException{
        super(owner, balance);
        setType(type);
    }
    /**
     * Constructor for an investment with a given number, owner, balance, and type
     * @param number the account number
     * @param owner the account owner's name
     * @param balance the initial balance
     * @param type the type of investment
     */
    public Investment(long number, String owner, double balance, String type) throws BadFormatException{
        super(number, owner, balance);
        setType(type);
    }
    /**
     * Accessor method for the type of investment
     * @return the type of investment
     */
    public String getType() {
        return type;
    }
    /**
     * Mutator method for the type of investment
     * @param type the new type of investment
     */
    public void setType(String type) throws BadFormatException{
        if(!type.equals("Growth") && !type.equals("Property") && !type.equals("Shares")){
            throw new BadFormatException("Bad Investment type: \"" + type + "\", should be [Property|Growth|Shares]");
        }
        this.type = type;
    }
    /**
     * Returns the profit or loss from this investment- profits 5% if risk >= 0.5, losses 2% otherwise
     * 
     * @param risk the risk factor
     * @return the profit or loss amount
     */
    public double getProfitOrLoss(double risk){
        double amt;
        if(risk >= 0.5){
            amt = 0.05 * getBalance();
        }else{
            amt = -0.02 * getBalance();
        }
        deposit(amt);
        return amt;
    }
    /**
     * Returns a string representation of this object
     * @return a string representation of this object
     */
    @Override
    public String toString(){
        return String.format("%-16s%-16d%-31s$%-14.2f%-12s",
                             "Investment", getNumber(), getOwner(), getBalance(), type);
    }
    /**
     * Returns a string representation of the account for file output
     * 
     * @return a string representation of the account for file output
     */
    @Override
    public String fileString(){
        return String.format("Investment,%d,%s,%.2f,%s",
                             getNumber(), getOwner(), getBalance(), type);
    }
}