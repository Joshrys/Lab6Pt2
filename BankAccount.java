import java.util.Scanner;
/**
 * Allows for creation of a bank account object which stores balance (accounting for deposits, 
 * withdrawals, and interest).
 *
 * @author Joshua Rysedorph, jrysedorph@student.sdccd.edu
 * @version V1.0
 * @since 3/29/2026
 */
public class BankAccount {
    double balance, deposit, withdraw, interest, monthlyIntRate;
    
    /**
     * Default constructor for objects of class BankAccount
     */
    public BankAccount() {
        monthlyIntRate = 0.044/12;
    }
    
    /**
     * Parameterized constructor for objects of class BankAccount
     * 
     * @param  inBalance  initial balance of the account
     * @param  intRate  interest rate for the account
     */
    public BankAccount(int inBalance, double intRate) {
        balance = inBalance;
        monthlyIntRate = (intRate / 100.0) / 12;
    }
    
    /**
     * Parameterized constructor for objects of class BankAccount
     * 
     * @param  inBalance  initial balance of the account
     * @param  intRate  interest rate for the account
     */
    public BankAccount(double inBalance, double intRate) {
        balance = inBalance;
        monthlyIntRate = (intRate / 100.0) / 12;
    }

    /**
     * Method to deposit into bank account object
     *
     * @param  add  deposit amount
     */
    public void makeDeposit(double add) {
        balance += add;
        deposit += add;
    }
    
    /**
     * Method to deposit into bank account object (with a whole number)
     *
     * @param  add  deposit amount
     */
    public void makeDeposit(int add) {
        balance += add;
        deposit += add;
    }
    
    /**
     * Method to withdraw from bank account object
     *
     * @param  sub  withdrawal amount
     */
    public void makeWithdraw(double sub) {
        balance -= sub;
        withdraw += sub;
    }
    
    /**
     * Method to withdraw from bank account object (whole number)
     *
     * @param  sub  withdrawal amount
     */
    public void makeWithdraw(int sub) {
        balance -= sub;
        withdraw += sub;
    }
    
    /**
     * Method to calculate monthly interest earned by bank account object
     */
    public void calcInterest() {
        if (balance > 0) {
            interest += balance * monthlyIntRate;
        }
    }
    
    /**
     * Gets balance of bank account
     * 
     * @return  balance of the bank account (including interest)
     */
    public double getBalance() {
        return balance + interest;
    }
    
    /**
     * Gets the total deposit amount
     *
     * @return  amount deposited
     */
    public double getDeposit() {
        return deposit;
    }
    
    /**
     * Gets the total withdrawal amount
     *
     * @return  amount withdrawn
     */
    public double getWithdraw() {
        return withdraw;
    }
    
    /**
     * Gets the total interest amount
     *
     * @return  interest earned
     */
    public double getInterest() {
        return interest;
    }
}
