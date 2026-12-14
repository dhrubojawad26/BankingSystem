<p align="center">
  <img src="https://img.shields.io/badge/Daffodil%20International%20University-0A3D91?style=for-the-badge" alt="DIU">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Concepts-OOP-2E8B57?style=for-the-badge" alt="OOP">
  <img src="https://img.shields.io/badge/GUI-Swing-blue?style=for-the-badge" alt="Swing">
</p>

<h1 align="center">NovaBank - Simple Banking System</h1>

<p align="center">
  A beginner-friendly Java Swing desktop banking application.<br>
  Built at Daffodil International University by <b>Zuvin Zawad</b> (ID: 252-35-052).
</p>

The interface uses one main window with a simple input area, clearly coloured action buttons, bordered white panels, an account table and a recent-transactions area.

## Features

- Create Savings and Current accounts.
- Deposit and withdraw money.
- Transfer money between two accounts.
- Search-free, simple account selection by entering an account number.
- Show all accounts with their type and current balance.
- Display recent banking activity.
- Reject invalid amounts and show clear `JOptionPane` messages.
- Prevent duplicate account numbers.

## OOP pillars

1. **Encapsulation:** private fields in `Account`, accessed through getters and methods.
2. **Abstraction:** `Account` is abstract and declares `withdraw()`.
3. **Inheritance:** `SavingsAccount` and `CurrentAccount` extend `Account`.
4. **Polymorphism:** each subclass implements its own `withdraw()` rule. The GUI calls `withdraw()` using an `Account` reference.

`Transaction` is an additional class for transaction records.

## Account rules

- Savings account opening balance must be at least 500. Withdrawals cannot reduce the balance below 500.
- Current account opening balance cannot be below -1000. Withdrawals cannot reduce the balance below -1000.
- Deposit, withdrawal and transfer amounts must be greater than zero.
- A transfer checks the sender's withdrawal rule before completing.

## Project files

```text
src/
    Main.java
    BankingGUI.java
    BankingSystem.java
    Account.java
    SavingsAccount.java
    CurrentAccount.java
    Transaction.java
```

`Main.java` only launches the application. `BankingGUI.java` handles the interface, while `BankingSystem.java` contains the banking operations and account data.

## Run in Eclipse

1. Create a Java Project named `SimpleBankingSystem`.
2. Put all seven `.java` files inside the `src` folder.
3. Do not add a package declaration unless it is added consistently to all files.
4. Right-click `Main.java` and select **Run As > Java Application**.
5. Use a standard JDK (Java 8 or later). No external libraries are needed.

## How to use

- To create an account, fill in all four input fields and click **Create Account**.
- To deposit or withdraw, enter the account number in the first field and the amount in the Amount field.
- To transfer, click **Transfer** and enter the sender, receiver and amount in the dialogs.
- Click **Show All** to refresh the account table.

## Limitations

This is an educational banking simulator, not a real banking service. Accounts and transactions are stored in `ArrayList` objects and are lost when the program closes. There is no real payment processing, login system or database.

## Author

**Zuvin Zawad**<br>
ID: 252-35-052<br>
Daffodil International University
