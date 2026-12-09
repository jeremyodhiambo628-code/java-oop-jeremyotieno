public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // Default constructor creates a valid account with no opening balance.
    public BankAccount() {
        this("UNASSIGNED", "Unassigned", "Savings", 0.0);
    }

    // Parameterised constructor sets all account details at creation.
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {
        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);
        setInitialBalance(balance);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public String getAccountType() { return accountType; }
    public double getBalance() { return balance; }

    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        this.accountNumber = accountNumber.trim();
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }
        this.accountHolder = accountHolder.trim();
    }

    public void setAccountType(String accountType) {
        if (accountType == null) {
            throw new IllegalArgumentException("Account type must be Savings or Current.");
        }
        String type = accountType.trim();
        if (type.equalsIgnoreCase("Savings")) {
            this.accountType = "Savings";
        } else if (type.equalsIgnoreCase("Current")) {
            this.accountType = "Current";
        } else {
            throw new IllegalArgumentException("Account type must be Savings or Current.");
        }
    }

    private void setInitialBalance(double balance) {
        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Deposit must be a positive amount.");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be a positive amount.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds.");
        }
        balance -= amount;
    }

    public void displayAccountDetails() {
        System.out.println("Account number: " + accountNumber);
        System.out.println("Account holder: " + accountHolder);
        System.out.println("Account type: " + accountType);
        System.out.printf("Balance: %.2f%n%n", balance);
    }
}
