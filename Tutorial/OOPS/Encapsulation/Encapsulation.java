package OOPS.Encapsulation;

/*
 * Encapsulation:
 * Encapsulation is an OOP principle that binds data (variables)
 * and the methods that operate on that data into a single unit (class).
 *
 * It restricts direct access to an object's data using access modifiers
 * and provides controlled access through public methods.
 *
 * In Java, encapsulation is commonly achieved using:
 * 1. Private instance variables.
 * 2. Public getter and setter methods (or other controlled methods).
 */

class BankAccount {

    /*
     * Private Instance Variables:
     *
     * 'private' restricts direct access to these variables from
     * outside the BankAccount class.
     *
     * This protects the internal state of the BankAccount object
     * from unauthorized or invalid modifications.
     */
    private String accountHolder;
    private double balance;

    /*
     * Constructor:
     * Initializes the accountHolder and balance when an object is created.
     *
     * Validation ensures that an account cannot be created
     * with a negative opening balance.
     */
    public BankAccount(String accountHolder, double openingBalance) {

        this.accountHolder = accountHolder;

        // Validating the opening balance before assigning it.
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }

        this.balance = openingBalance;
    }

    /*
     * Getter Method:
     * Provides controlled read-only access to the private accountHolder variable.
     * It allows other classes to retrieve the account holder's name
     * without directly accessing the private variable.
     */
    public String getAccountHolder() {
        return accountHolder;
    }

    /*
     * Getter Method:
     * Provides read-only access to the private balance variable.
     * External classes can check the balance but cannot directly modify it.
     */
    public double getBalance() {
        return balance;
    }

    /*
     * Deposit Method:
     * Provides controlled access to modify the private balance variable.
     *
     * Instead of allowing direct modification of balance,
     * this method validates the deposit amount before updating it.
     *
     * This ensures that only valid transactions can modify the balance.
     */
    public void deposit(double amount) {

        // Deposit amount must be greater than zero.
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }

        balance += amount;
    }

    /*
     * Withdraw Method:
     * Provides another controlled way to modify the private balance.
     *
     * Before withdrawing money, it checks:
     * 1. The withdrawal amount must be positive.
     * 2. The withdrawal amount must not exceed the available balance.
     *
     * Returns true if withdrawal is successful, otherwise false.
     */
    public boolean withdraw(double amount) {

        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }
}

public class Encapsulation {

    public static void main(String[] args) {

        // Creating a BankAccount object with an initial balance of 1000.
        BankAccount account = new BankAccount("Aritra", 1_000);

        /*
         * Modifying the private balance through public methods.
         * Direct access such as account.balance is not allowed
         * because balance is declared private.
         */
        account.deposit(500);

        boolean withdrawn = account.withdraw(300);

        // Accessing private data through public getter methods.
        System.out.println("Account holder: " + account.getAccountHolder());
        System.out.println("Withdrawal successful: " + withdrawn);
        System.out.println("Current balance: " + account.getBalance());
    }
}