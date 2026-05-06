class SavingsAccount extends Account {
    private final double interestRate = 0.05;

    public SavingsAccount(int accountNumber) {
        super(accountNumber);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn from savings.");
        } else {
            System.out.println("Insufficient balance!");
        }
    }
}