public class Account {

    private static int nextAccNo = 1000;

    private int accountNumber;
    private double balance;

    public Account(double startingBalance) {
        accountNumber = nextAccNo;
        nextAccNo++;
        balance = startingBalance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            return true;
        }
        return false;
    }

    public boolean transfer(Account receiver, double amount) {
        if (receiver == null) return false;

        boolean ok = withdraw(amount);
        if (ok) {
            receiver.deposit(amount);
            return true;
        }
        return false;
    }
}
