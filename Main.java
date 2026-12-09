public class Main {
    public static void main(String[] args) {
        BankAccount savings = new BankAccount();
        BankAccount current = new BankAccount("BA1002", "Amina Otieno", "Current", 1500.00);

        savings.setAccountNumber("BA1001");
        savings.setAccountHolder("Brian Kamau");
        savings.setAccountType("Savings");
        savings.deposit(500.00);

        System.out.println("Account number: " + savings.getAccountNumber());
        System.out.println("Account holder: " + savings.getAccountHolder());
        System.out.println("Account type: " + savings.getAccountType());
        savings.displayAccountDetails();
        current.displayAccountDetails();

        savings.withdraw(100.00);
        current.deposit(250.00);
        current.withdraw(300.00);

        try {
            savings.deposit(-50.00);
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid deposit: " + exception.getMessage());
        }

        try {
            current.withdraw(5000.00);
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid withdrawal: " + exception.getMessage());
        }

        System.out.println("Balances after transactions:");
        savings.displayAccountDetails();
        current.displayAccountDetails();
    }
}
