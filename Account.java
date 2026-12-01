import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//represents a single bank account with encapsulated state and validation.
public class Account {

    private final String accountName;
    private final String pin;
    private BigDecimal balance;
    private final List<String> history = new ArrayList<>();

    public Account(String accountName, String pin, BigDecimal initialBalance) {
        if (accountName == null || accountName.isBlank()) {
            throw new IllegalArgumentException("Account name cannot be empty.");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }
        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.accountName = accountName.trim();
        this.pin = pin;
        this.balance = initialBalance.setScale(2, RoundingMode.HALF_UP);
        this.history.add("Account opened with balance: " + this.balance);
    }

    public boolean checkPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public void deposit(BigDecimal amount) {
        BigDecimal validAmount = validateAmount(amount);
        balance = balance.add(validAmount);
        history.add("Deposited: +" + validAmount + " | Balance: " + balance);
    }

    public void withdraw(BigDecimal amount) {
        BigDecimal validAmount = validateAmount(amount);
        if (validAmount.compareTo(balance) > 0) {
            throw new IllegalStateException("Insufficient balance.");
        }
        balance = balance.subtract(validAmount);
        history.add("Withdrew: -" + validAmount + " | Balance: " + balance);
    }

    public String getAccountName() {
        return accountName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public List<String> getHistory() {
        return Collections.unmodifiableList(history);
    }

    private BigDecimal validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        return amount.setScale(2, RoundingMode.HALF_UP);
    }
}