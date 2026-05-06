import java.util.ArrayList;

class Customer extends Person {
    private final ArrayList<Account> accounts;

    public Customer(String name, String id) {
        super(name, id);
        accounts = new ArrayList<>();
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    @Override
    public void displayInfo() {
        System.out.println("Name: " + name + " | ID: " + id);
    }
}