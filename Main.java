import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n=== BANK SYSTEM ===");
            System.out.println("1. Add Customer");
            System.out.println("2. Create Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Display Customers");
            System.out.println("7. Exit");

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = input.next();
                    System.out.print("Enter ID: ");
                    String id = input.next();

                    Customer c = new Customer(name, id);
                    bank.addCustomer(c);
                    break;

                case 2:
                    System.out.print("Enter customer ID: ");
                    id = input.next();
                    Customer cust = bank.findCustomer(id);

                    if (cust != null) {
                        System.out.print("Enter account number: ");
                        int accNum = input.nextInt();

                        Account acc = new SavingsAccount(accNum);
                        cust.addAccount(acc);

                        System.out.println("Account created.");
                    } else {
                        System.out.println("Customer not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter customer ID: ");
                    id = input.next();
                    cust = bank.findCustomer(id);

                    if (cust != null) {
                        Account acc = cust.getAccounts().get(0);
                        System.out.print("Amount: ");
                        double amt = input.nextDouble();
                        acc.deposit(amt);
                    }
                    break;

                case 4:
                    System.out.print("Enter customer ID: ");
                    id = input.next();
                    cust = bank.findCustomer(id);

                    if (cust != null) {
                        Account acc = cust.getAccounts().get(0);
                        System.out.print("Amount: ");
                        double amt = input.nextDouble();
                        acc.withdraw(amt);
                    }
                    break;

                case 5:
                    System.out.print("Enter customer ID: ");
                    id = input.next();
                    cust = bank.findCustomer(id);

                    if (cust != null) {
                        Account acc = cust.getAccounts().get(0);
                        System.out.println("Balance: " + acc.getBalance());
                    }
                    break;

                case 6:
                    bank.displayAllCustomers();
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }
}