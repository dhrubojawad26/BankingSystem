import java.util.ArrayList;

public class BankingSystem {
    private ArrayList<Account> accounts = new ArrayList<Account>();
    private ArrayList<Transaction> transactions = new ArrayList<Transaction>();
    private BankingGUI gui;

    public BankingSystem(BankingGUI gui) {
        this.gui = gui;
    }

    public void createAccount(String number, String name, String type, String amountText) {
        try {
            number = number.trim();
            name = name.trim();

            if (number.isEmpty() || name.isEmpty()) {
                throw new IllegalArgumentException("Enter the account number and holder name.");
            }
            if (findAccount(number) != null) {
                throw new IllegalArgumentException("This account number already exists.");
            }

            double amount = readAmount(amountText);

            Account account;
            if (type.equals("Savings")) {
                account = new SavingsAccount(number, name, amount);
            } else {
                account = new CurrentAccount(number, name, amount);
            }

            accounts.add(account);
            addTransaction("Account opened", number, amount);
            gui.updateAccounts(accounts);
            gui.clearFields();
            gui.showMessage("Account created successfully.");
        } catch (NumberFormatException ex) {
            gui.showError("Enter a valid amount.");
        } catch (IllegalArgumentException ex) {
            gui.showError(ex.getMessage());
        }
    }

    public void depositMoney(String number, String amountText) {
        try {
            Account account = getAccount(number);
            double amount = readAmount(amountText);

            account.deposit(amount);
            addTransaction("Deposit", account.getAccountNumber(), amount);
            gui.updateAccounts(accounts);
            gui.showMessage("Deposit completed successfully.");
        } catch (NumberFormatException ex) {
            gui.showError("Enter a valid amount.");
        } catch (IllegalArgumentException ex) {
            gui.showError(ex.getMessage());
        }
    }

    public void withdrawMoney(String number, String amountText) {
        try {
            Account account = getAccount(number);
            double amount = readAmount(amountText);

            account.withdraw(amount);
            addTransaction("Withdrawal", account.getAccountNumber(), amount);
            gui.updateAccounts(accounts);
            gui.showMessage("Withdrawal completed successfully.");
        } catch (NumberFormatException ex) {
            gui.showError("Enter a valid amount.");
        } catch (IllegalArgumentException ex) {
            gui.showError(ex.getMessage());
        }
    }

    public void transferMoney(String senderNumber, String receiverNumber, String amountText) {
        try {
            Account sender = getAccount(senderNumber);
            Account receiver = getAccount(receiverNumber);

            if (sender == receiver) {
                throw new IllegalArgumentException("Sender and receiver must be different accounts.");
            }

            double amount = readAmount(amountText);

            if (sender instanceof SavingsAccount
                    && sender.getBalance() - amount < 500) {
                throw new IllegalArgumentException("Savings accounts must keep at least 500.");
            }
            if (sender instanceof CurrentAccount
                    && sender.getBalance() - amount < -1000) {
                throw new IllegalArgumentException("Current accounts cannot go below -1000.");
            }

            sender.withdraw(amount);
            receiver.deposit(amount);

            addTransaction("Transfer sent to " + receiver.getAccountNumber(),
                    sender.getAccountNumber(), amount);
            addTransaction("Transfer received from " + sender.getAccountNumber(),
                    receiver.getAccountNumber(), amount);

            gui.updateAccounts(accounts);
            gui.showMessage("Transfer completed successfully.");
        } catch (NumberFormatException ex) {
            gui.showError("Enter a valid transfer amount.");
        } catch (IllegalArgumentException ex) {
            gui.showError(ex.getMessage());
        }
    }

    private Account getAccount(String number) {
        if (number == null || number.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter an account number.");
        }

        Account account = findAccount(number.trim());
        if (account == null) {
            throw new IllegalArgumentException("Account not found.");
        }
        return account;
    }

    private Account findAccount(String number) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equalsIgnoreCase(number)) {
                return account;
            }
        }
        return null;
    }

    private double readAmount(String amountText) {
        double amount = Double.parseDouble(amountText.trim());
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        return amount;
    }

    private void addTransaction(String type, String accountNumber, double amount) {
        transactions.add(new Transaction(type, accountNumber, type, amount));
        gui.addTransaction(type, accountNumber, amount);
    }

    public void showAllAccounts() {
        gui.updateAccounts(accounts);
    }
}
