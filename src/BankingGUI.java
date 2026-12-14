import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class BankingGUI {
    private BankingSystem bankingSystem;

    private JFrame frame;
    private JTextField accountNumberField;
    private JTextField holderNameField;
    private JTextField amountField;
    private JComboBox<String> accountTypeBox;
    private DefaultTableModel accountTableModel;
    private JTextArea transactionArea;

    private final Color NAVY = new Color(31, 48, 76);
    private final Color BLUE = new Color(48, 112, 220);
    private final Color TEAL = new Color(20, 150, 135);
    private final Color BACKGROUND = new Color(245, 247, 251);

    public BankingGUI() {
        bankingSystem = new BankingSystem(this);
        createWindow();
    }

    private void createWindow() {
        frame = new JFrame("DIU - Banking System");
        frame.setSize(900, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setBackground(BACKGROUND);

        JLabel heading = new JLabel("  Daffodil  |  BANKING SYSTEM");
        heading.setOpaque(true);
        heading.setBackground(NAVY);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 21));
        heading.setBorder(BorderFactory.createEmptyBorder(18, 10, 18, 10));

        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 8, 8));
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 220, 235), 1),
            BorderFactory.createTitledBorder("Account Information")
        ));

        accountNumberField = new JTextField();
        holderNameField = new JTextField();
        amountField = new JTextField();
        accountTypeBox = new JComboBox<String>(new String[] {"Savings", "Current"});

        inputPanel.add(new JLabel("Account Number"));
        inputPanel.add(new JLabel("Holder Name"));
        inputPanel.add(new JLabel("Amount"));
        inputPanel.add(new JLabel("Account Type"));
        inputPanel.add(accountNumberField);
        inputPanel.add(holderNameField);
        inputPanel.add(amountField);
        inputPanel.add(accountTypeBox);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 8, 8));
        buttonPanel.setBackground(BACKGROUND);

        JButton createButton = makeButton("Create Account", BLUE);
        JButton depositButton = makeButton("Deposit", TEAL);
        JButton withdrawButton = makeButton("Withdraw", new Color(213, 139, 48));
        JButton transferButton = makeButton("Transfer", new Color(125, 91, 180));
        JButton showButton = makeButton("Show All", NAVY);

        buttonPanel.add(createButton);
        buttonPanel.add(depositButton);
        buttonPanel.add(withdrawButton);
        buttonPanel.add(transferButton);
        buttonPanel.add(showButton);

        JPanel topPanel = new JPanel(new BorderLayout(8, 8));
        topPanel.setBackground(BACKGROUND);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 12, 5, 12));
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        accountTableModel = new DefaultTableModel(
            new String[] {"Account Number", "Holder Name", "Type", "Balance"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable accountTable = new JTable(accountTableModel);
        accountTable.setBackground(Color.WHITE);
        accountTable.setForeground(new Color(35, 45, 60));
        accountTable.setGridColor(new Color(220, 226, 235));
        accountTable.setFillsViewportHeight(true);
        accountTable.setRowHeight(27);
        accountTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        accountTable.getTableHeader().setBackground(new Color(225, 234, 247));

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 220, 235), 1),
            BorderFactory.createTitledBorder("All Bank Accounts")
        ));
        tablePanel.add(new JScrollPane(accountTable), BorderLayout.CENTER);

        transactionArea = new JTextArea(6, 20);
        transactionArea.setEditable(false);
        transactionArea.setBackground(Color.WHITE);
        transactionArea.setForeground(new Color(35, 45, 60));
        transactionArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane transactionScroll = new JScrollPane(transactionArea);
        transactionScroll.setPreferredSize(new java.awt.Dimension(100, 125));
        transactionScroll.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 220, 235), 1),
            BorderFactory.createTitledBorder("Recent Transactions")
        ));

        JPanel centerPanel = new JPanel(new BorderLayout(8, 8));
        centerPanel.setBackground(BACKGROUND);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(5, 12, 12, 12));
        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(tablePanel, BorderLayout.CENTER);
        centerPanel.add(transactionScroll, BorderLayout.SOUTH);

        frame.add(heading, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);

        createButton.addActionListener(e -> bankingSystem.createAccount(
            accountNumberField.getText(),
            holderNameField.getText(),
            (String) accountTypeBox.getSelectedItem(),
            amountField.getText()
        ));

        depositButton.addActionListener(e -> bankingSystem.depositMoney(
            accountNumberField.getText(), amountField.getText()
        ));

        withdrawButton.addActionListener(e -> bankingSystem.withdrawMoney(
            accountNumberField.getText(), amountField.getText()
        ));

        transferButton.addActionListener(e -> transferDialog());

        showButton.addActionListener(e -> bankingSystem.showAllAccounts());

        frame.setVisible(true);
    }

    private JButton makeButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        return button;
    }

    private void transferDialog() {
        String sender = JOptionPane.showInputDialog(frame, "Enter sender account number:");
        if (sender == null) {
            return;
        }

        String receiver = JOptionPane.showInputDialog(frame, "Enter receiver account number:");
        if (receiver == null) {
            return;
        }

        String amount = JOptionPane.showInputDialog(frame, "Enter transfer amount:");
        if (amount == null) {
            return;
        }

        bankingSystem.transferMoney(sender, receiver, amount);
    }

    public void updateAccounts(ArrayList<Account> accounts) {
        accountTableModel.setRowCount(0);

        for (Account account : accounts) {
            accountTableModel.addRow(new Object[] {
                account.getAccountNumber(),
                account.getHolderName(),
                account.getAccountType(),
                String.format("%.2f", account.getBalance())
            });
        }
    }

    public void addTransaction(String type, String accountNumber, double amount) {
        transactionArea.append(type + " | Account: " + accountNumber
            + " | Amount: " + String.format("%.2f", amount) + "\n");
    }

    public void clearFields() {
        accountNumberField.setText("");
        holderNameField.setText("");
        amountField.setText("");
        accountTypeBox.setSelectedIndex(0);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(frame, message);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(frame, message, "Operation Rejected",
            JOptionPane.ERROR_MESSAGE);
    }
}
