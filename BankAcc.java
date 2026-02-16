public class BankAcc {
    private double balance = 0;

    // Public method
    public void deposit(double amount) {
        if (validateAmount(amount)) {
            balance += amount;
            System.out.println("Deposit successful. Balance: " + balance);
        } else {
            System.out.println("Invalid amount!");
        }
    }

    // Private method
    private boolean validateAmount(double amount) {
        return amount > 0;
    }
    public static void main(String[] args) {
        BankAcc acc = new BankAcc();
        acc.deposit(500);
        acc.deposit(-100);
    }
}
