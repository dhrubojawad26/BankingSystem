// Inheritance: CurrentAccount inherits the shared structure from Account.
public class CurrentAccount extends Account {
    private static final double OVERDRAFT_LIMIT = -1000.0;

    public CurrentAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);

        if (openingBalance < OVERDRAFT_LIMIT) {
            throw new IllegalArgumentException("A current account cannot start below -1000.");
        }
    }

    // Polymorphism: current accounts use their own overdraft withdrawal rule.
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (getBalance() - amount < OVERDRAFT_LIMIT) {
            throw new IllegalArgumentException("Current accounts cannot go below -1000.");
        }
        setBalance(getBalance() - amount);
    }

    @Override
    public String getAccountType() {
        return "Current";
    }
}
