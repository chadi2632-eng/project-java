import java.util.ArrayList;

class Bank {
    private ArrayList<Customer> customers;

    public Bank() {
        customers = new ArrayList<>();
    }

    public void addCustomer(Customer c) {
        customers.add(c);
    }

    public Customer findCustomer(String id) {
        for (Customer c : customers) {
            if (c.id.equals(id)) {
                return c;
            }
        }
        return null;
    }

    public void displayAllCustomers() {
        for (Customer c : customers) {
            c.displayInfo();
        }
    }
}