public class Customer {

    private static int nextId = 1;


    private int customerId;
    private String firstName;
    private String lastName;
    private Account account;

    public Customer(String firstName, String lastName) {
        customerId = nextId;
        nextId++;
        this.firstName = firstName;
        this.lastName = lastName;
        account = null;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public Account getAccount() {
        return account;
    }

    public boolean hasAccount() {
        return account != null;
    }

    public void setAccount(Account a) {
        account = a;
    }

    public void displayDetails() {
        System.out.print("ID: " + customerId + ", Name: " + firstName + " " + lastName);

        if (account != null) {
            System.out.println(", Acc#: " + account.getAccountNumber() + ", Balance: " + account.getBalance());
        } else {
            System.out.println(", No account");
        }
    }

}
