import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// A small class representing one completed banking transaction.
public class Transaction {
    private String type;
    private String accountNumber;
    private String details;
    private double amount;
    private LocalDateTime dateTime;

    public Transaction(String type, String accountNumber, String details, double amount) {
        this.type = type;
        this.accountNumber = accountNumber;
        this.details = details;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
    }

    public Object[] toTableRow() {
        String date = dateTime.format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));
        return new Object[] {date, type, accountNumber, details, String.format("%.2f", amount)};
    }
}
