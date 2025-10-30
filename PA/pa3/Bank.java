import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.Arrays;
/**
 * The bank object holds bank accounts 
 */
public class Bank{
    private BankAccount[] accounts;
    private BankAccount[] closed;
    private int count;
    private int closedCount; 

    /**
     * Creates a bank with 50 spaces for accounts and no current accounts, also 50 spaces for closed accounts
     */
    public Bank(){
        accounts = new BankAccount[50];
        count = 0;
        closedCount = 0;
        closed = new BankAccount[50];
    }
    /**
     * Creates an empty bank and calls read to populate it from a file
     * @param filename the name of the file to read accounts from
     */
    public Bank(String filename){
        accounts = new BankAccount[50];
        count = 0;
        closedCount = 0;
        closed = new BankAccount[50];
        read(filename);
    }

    /**
     * Reads accounts from a file and adds them to the bank
     * @param filename the name of the file to read accounts from
     */
    private void read(String filename){
        File file = new File(filename); //Create file
        try{
            Scanner readFile = new Scanner(file); 
            while(readFile.hasNextLine()){
                String line = readFile.nextLine();
                String[] parts = line.split(",");
                try{
                    long number;
                    double balance;
                    // Try parsing account number
                    try {
                        number = Long.parseLong(parts[1]);
                    } catch (NumberFormatException e) {
                        System.out.println("Error at line: " + line);
                        System.out.println("Invalid format for the account number \"" + parts[1] + "\", must be a long integer");
                        continue;
                    }
                    // Try parsing balance
                    try {
                        balance = Double.parseDouble(parts[3]);
                    } catch (NumberFormatException e) {
                        System.out.println("Error at line: " + line);
                        System.out.println("Invalid format for the balance \"" + parts[3] + "\", must be a double");
                        continue;
                    }
                    if(parts[0].equals("Savings")){
                        double interest;
                        try {
                            interest = Double.parseDouble(parts[4]);
                        } catch (NumberFormatException e) {
                            System.out.println("Error at line: " + line);
                            System.out.println("Invalid format for the interest \"" + parts[4] + "\", must be a double");
                            continue;
                        }
                        Savings s = new Savings(number, parts[2], balance, interest);
                        if(parts.length == 6){
                            addClosed(s);
                        }else{
                            add(s);
                        }
                    }
                    else if(parts[0].equals("Investment")){
                        Investment i = new Investment(number, parts[2], balance, parts[4]);
                        if(parts.length == 6){
                            addClosed(i);
                        }else{
                            add(i);
                        }
                    }else if(parts[0].equals("Checking")){
                        Checking c = new Checking(number, parts[2], balance);
                        if(parts.length == 5){
                            addClosed(c);
                        }else{
                            add(c);
                        }
                    }else{
                        throw new BadFormatException("Invalid type of account: " + parts[0] + ", should be [Checking|Savings|Investment]");
                    }
                }
                catch(BadFormatException e){
                    System.out.println("Error at line: " + line);
                    System.out.println(e.getMessage());
                }
            }
            readFile.close();
        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }
    }
    /**
     * Returns the number of accounts in the bank.
     */
    public int size(){
        return count;
    }
    /**
     * Adds a bank account to the bank if it is not full
     * @param ba the bank account to add
     */
    public void add(BankAccount ba){
        if(count < accounts.length){
            accounts[count] = ba;
            count++;
        }
    }
    /**
     * Returns a bank account of a given account number or null if it is not found
     * @param number the account number to find
     */
    public BankAccount find(long number){
        for(int i = 0; i < count; i++){
            if(accounts[i].getNumber() == number){
                return accounts[i];
            }
        }
        return null;
    }
    /**
     * Removes an account from the bank of a given account number, returns the account if found and removed and null otherwise
     * @param number the account number to remove
     * @return the removed bank account or null if not found
     */
    public BankAccount remove(long number){
        for(int i = 0; i < count; i++){
            if(accounts[i].getNumber() == number){
                BankAccount temp = accounts[i];
                for(int j = i + 1; j < count; j++){
                    accounts[j - 1] = accounts[j];
                }
                accounts[count] = null;
                count--;
                return temp;
            }
        }
        return null;
    }

    /**
     * Sorts the accounts in the bank by their balance
     */
    public void sort(){
        BankAccount[] activeAccounts = new BankAccount[count];
        for(int i=0;i<count;i++){
            activeAccounts[i] = accounts[i];
        }
        Arrays.sort(activeAccounts);
        for(int i=0;i<count;i++){
            accounts[i] = activeAccounts[i];
        }
    }

    /**
     * Saves the accounts in the bank to a file
     * @param filename the name of the file to save the accounts to
     */
    public void save(String filename){
        File file = new File(filename);
        try{
            PrintWriter writer = new PrintWriter(file);
            for(int i = 0; i < count; i++){
                writer.println(accounts[i].fileString());
            }
            for(int i=0;i<closedCount;i++){
                writer.println(closed[i].fileString() + ",closed");
            }
            writer.close();
        }
        catch(FileNotFoundException e){
            System.out.println("Error: File not found.");
        }
    }   

    /**
     * Returns a string representation of the bank and its accounts
     * @return a string representation of the bank and its accounts
     */
    public String toString(){
        //Trying to use format string and also make it look pretty like in the example doc
        String str = String.format("%-16s%-16s%-31s%-14s%-11s\n",
                   "Type","Number","Owner","Balance","Interest/Type");
        for (int i = 0; i < count; i++) {
            str += accounts[i].toString() + "\n";
        }
        return str;
    }

    /**
     * Accessor for the number of closed accounts
     * @return the number of closed accounts
     */
    public int closedSize(){
        return closedCount;
    }

    /**
     * Adds a closed account to the bank
     * @return Bank account to add
     */
    private void addClosed(BankAccount ba){
        if(closedCount < closed.length){
            closed[closedCount] = ba;
            closedCount++;
        }
    }

    /**
     * Invokes the applyMonthlyInterest method on all Savings accounts
     */
    public void updateSavings(){
        int num = 0;
        for(int i = 0; i < count; i++){
            if(accounts[i] instanceof Savings){
                ((Savings)accounts[i]).applyMonthlyInterest();
                num++;
            }
        }
        System.out.println(num + " Savings accounts updated");
    }

    /**
     * Invokes the getProfitOrLoss method on al Investment accounts
     * @param risk Risk to use in the method
     */
    public void updateInvestment(double risk){
        int num = 0;
        for(int i = 0; i < count; i++){
            if(accounts[i] instanceof Investment){
                ((Investment)accounts[i]).getProfitOrLoss(risk);
                num++;
            }
        }
        System.out.println(num + " Investment accounts were updated");
    }

    /**
     * Prints out all Checking Accounts in the Bank
     */
    public void viewChecking(){
        int num = 0;
        for(int i = 0; i < count; i++){
            if(accounts[i] instanceof Checking){
                System.out.println(accounts[i].toString());
                num++;
            }
        }
        System.out.println("There are " + num + " Checking accounts");
    }

    /**
     * Prints all savings accounts in the bank
     */
    public void viewSavings(){
        int num = 0;
        for(int i = 0; i < count; i++){
            if(accounts[i] instanceof Savings){
                System.out.println(accounts[i].toString());
                num++;
            }
        }
        System.out.println("There are " + num + " Savings accounts");
    }

    /**
     * Prints all investment accounts in the bank
     */
    public void viewInvestment(){
        int num = 0;
        for(int i = 0; i < count; i++){
            if(accounts[i] instanceof Investment){
                System.out.println(accounts[i].toString());
                num++;
            }
        }
        System.out.println("There are " + num + " Investment accounts");
    }

    /**
     * Prints all closeable accounts in the bank
     */
    public void viewCloseable(){
        int num = 0;
        for(int i = 0; i < count; i++){
            if(accounts[i].isCloseable()){
                System.out.println(accounts[i].toString());
                num++;
            }
        }
        if(num != 0){
            System.out.println(num + " accounts are closeable");
        }else{
            System.out.println("There are no closeable accounts");
        }
    }

    /**
     * Prints all closed accounts in the bank
     */
    public void viewClosed(){
        for(int i=0;i<closedCount;i++){
            System.out.println(closed[i].toString());
        }
        System.out.println(closedCount + " accounts are closed");
    }

    /**
     * closes all closeable accounts in the bank
     */
    public void closeAccounts(){
        int num = 0;
        for(int i=0;i<count;i++){
            if(accounts[i].isCloseable()){
                num++;
                addClosed(accounts[i]);
                remove(accounts[i].getNumber());
                i--;
            }
        }
        if(num != 0){
            System.out.println(num + " accounts were closed");
        }else{
            System.out.println("No account closed: there are no closeable accounts");
        }
    }


}