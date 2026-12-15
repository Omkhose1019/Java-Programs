// Step 1: Create User Defined Exception
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// Step 2: Bank Account class
class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void withdraw(double amount) throws  InsufficientBalanceException{
        if (balance - amount < 1000) {
            throw new InsufficientBalanceException("Withdrawal denied! Minimum balance of ₹1000 must be maintained.");
        }
        balance -= amount;
        System.out.println("Withdrawal of " + amount + " successful. Remaining balance: ₹" + balance);
    }
}

// Step 3: Main class to test
public class Real_Time_Ex_UDE1{
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Om Khose", 5000);

        try {
            acc.withdraw(3000);  // ✅ allowed
            acc.withdraw(1500);  // ❌ will throw exception
        } catch (InsufficientBalanceException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
