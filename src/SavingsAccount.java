// Inheritance: SavingsAccount inherits the shared fields and methods from Account.
public class SavingsAccount extends Account {
    private static final double MINIMUM_BALANCE = 500.0;

    public SavingsAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);

        if (openingBalance < MINIMUM_BALANCE) {
            throw new IllegalArgumentException("A savings account must start with at least 500.");
        }
    }

    // Polymorphism: savings accounts apply their own withdrawal rule.
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (getBalance() - amount < MINIMUM_BALANCE) {
            throw new IllegalArgumentException("Savings accounts must keep at least 500.");
        }
        setBalance(getBalance() - amount);
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}
