class Transaction {
    private final String type;
    private final double amount;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
    }

    public void displayTransaction() {
        System.out.println(type + " : " + amount);
    }
}