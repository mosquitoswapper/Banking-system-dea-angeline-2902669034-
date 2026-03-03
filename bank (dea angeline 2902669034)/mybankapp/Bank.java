import java.util.ArrayList;
public class Bank {

    private ArrayList<Customer> customers;

    public Bank() {
        customers = new ArrayList<>();
    }

    // add
    public void addCustomer(String first, String last) {
        Customer c = new Customer(first, last);
        customers.add(c);
        System.out.println("cust added");
        c.displayDetails();
    }

    // output
    public void displayCustomers() {
        if (customers.size() == 0) {
            System.out.println("no customer");
            return;
        }

        for (Customer c : customers) {
            c.displayDetails();
        }
    }

    // search cust
    public void searchCustomerByFirstName(String firstName) {
        boolean found = false;

        for (Customer c : customers) {
            if (c.getFirstName().equalsIgnoreCase(firstName)) {
                c.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Customer not found.");
        }
    }

    // delete
    public void deleteCustomer(int id) {
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getCustomerId() == id) {
                customers.remove(i);
                System.out.println("Customer deleted.");
                return;
            }
        }
        System.out.println("id not found");
    }

    // create
    public void createAccount(int customerId, double startingBalance) {
        Customer c = findCustomerById(customerId);

        if (c == null) {
            System.out.println("custimer not found");
            return;
        }

        if (c.hasAccount()) {
            System.out.println("already exist");
            return;
        }

        Account a = new Account(startingBalance);
        c.setAccount(a);

        System.out.println("account created");
        c.displayDetails();
    }

    public Customer findCustomerById(int id) {
        for (Customer c : customers) {
            if (c.getCustomerId() == id) return c;
        }
        return null;
    }

    public Customer findCustomerByAccountNumber(int accNo) {
        for (Customer c : customers) {
            if (c.hasAccount() &&
                    c.getAccount().getAccountNumber() == accNo) {
                return c;
            }
        }
        return null;
    }

    public Account findAccount(int accNo) {
        Customer c = findCustomerByAccountNumber(accNo);
        if (c == null) return null;
        return c.getAccount();
    }

}
