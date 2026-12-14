// Abstraction: Account defines the common structure and behaviour of every bank account.
// Encapsulation: account data is private and is changed only through methods.
public abstract class Account {
    private String accountNumber;
    private String holderName;
    private double balance;

    public Account(String accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        setBalance(getBalance() + amount);
    }

    // Abstraction: every account type must provide its own withdrawal implementation.
    public abstract void withdraw(double amount);

    public abstract String getAccountType();
}
