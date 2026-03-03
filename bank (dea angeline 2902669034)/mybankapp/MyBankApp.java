import java.util.Scanner;

public class MyBankApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            //display
            System.out.println("chose one");
            System.out.println("1.add customer");
            System.out.println("2.search customer");
            System.out.println("3.delete customer");
            System.out.println("4.display customer");
            System.out.println("5.create acc");
            System.out.println("6. login");
            System.out.println("0. Quit");
            System.out.print("choose (type number) ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("firsname: ");
                String fn = sc.nextLine();
                System.out.print("lastname: ");
                String ln = sc.nextLine();
                bank.addCustomer(fn, ln);
            }

            else if (choice == 2) {
                System.out.print("Enter firts name ");
                String fn = sc.nextLine();
                bank.searchCustomerByFirstName(fn);
            }

            else if (choice == 3) {
                bank.displayCustomers();
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();
                sc.nextLine();
                bank.deleteCustomer(id);
            }

            else if (choice == 4) {
                bank.displayCustomers();
            }

            else if (choice == 5) {
                bank.displayCustomers();
                System.out.print("Enter customer ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter initial balance: ");
                double bal = sc.nextDouble();
                sc.nextLine();
                bank.createAccount(id, bal);
            }

            else if (choice == 6) {

                System.out.print("Enter account number: ");
                int accNo = sc.nextInt();
                sc.nextLine();

                Customer cust = bank.findCustomerByAccountNumber(accNo);

                if (cust == null) {
                    System.out.println("Account not found");
                } else {

                    while (true) {

                        System.out.println("\n-customer");
                        System.out.println("1.Balance");
                        System.out.println("2.Deposit");
                        System.out.println("3.Withdraw");
                        System.out.println("4.Transfer");
                        System.out.println("0.Back");
                        System.out.print("choose (number) ");

                        int c = sc.nextInt();
                        sc.nextLine();

                        Account acc = cust.getAccount();

                        if (c == 1) {
                            System.out.println("Balance: " + acc.getBalance());
                        }

                        else if (c == 2) {
                            System.out.print("Deposit amount: ");
                            double amt = sc.nextDouble();
                            sc.nextLine();
                            acc.deposit(amt);
                            System.out.println("New Balance: " + acc.getBalance());
                        }

                        else if (c == 3) {
                            System.out.print("Withdraw amount: ");
                            double amt = sc.nextDouble();
                            sc.nextLine();

                            boolean ok = acc.withdraw(amt);

                            if (ok) {
                                System.out.println("Withdraw successful");
                            } else {
                                System.out.println("Not enough money");
                            }

                            System.out.println("Balance: " + acc.getBalance());
                        }

                        else if (c == 4) {
                            System.out.print("Transfer to account number: ");
                            int toAcc = sc.nextInt();
                            sc.nextLine();
                            System.out.print("amount: ");
                            double amt = sc.nextDouble();
                            sc.nextLine();

                            Account receiver = bank.findAccount(toAcc);

                            if (receiver == null) {
                                System.out.println("acc not found");
                            } else {
                                boolean ok = acc.transfer(receiver, amt);

                                if (ok) {
                                    System.out.println("Transfer successful");
                                } else {
                                    System.out.println("Transfer failed");
                                }

                                System.out.println("Your Balance: " + acc.getBalance());
                            }
                        }

                        else if (c == 0) {
                            break;
                        }

                        else {
                            System.out.println("invalid");
                        }
                    }
                }
            }

            else if (choice == 0) {
                break;
            }

            else {
                System.out.println("");
            }
        }

        sc.close(); 
    }
}
