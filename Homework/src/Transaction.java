import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.Serializable;

public abstract class Transaction implements Serializable {
    
    private static final long serialVersionUID = 1L;
    private String transactionName;
    private double sum;
    private LocalDateTime transactionTime;

    public Transaction(String transactionName, double sum) {
        this.transactionName = transactionName;
        this.sum = sum;
        this.transactionTime = LocalDateTime.now();
    }

    public String getName() {
        return transactionName;
    }
    public double getSum() {
        return sum;
    }
    public String getFormattedTransactionTime() {
         DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
         return transactionTime.format(formatter);
    }
    public LocalDateTime getTransactionTime() {
        return transactionTime;
    }
}


