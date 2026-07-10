public class CurrentAc extends Account {
    private final double INTEREST_RATE = 0.0;
    private final double OVERDRAFT_LIMIT = 10000.0;
    public CurrentAc() {
        super();
    }
    public CurrentAc(long accountNumber,
                          Customer customer,
                          double balance) {

        super(accountNumber, customer, balance, "Current");
    }
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println(
                    "Withdrawal amount must be greater than zero.");
        }
        if (amount > (getBalance() + OVERDRAFT_LIMIT)) {
            System.out.println("Overdraft limit exceeded.");
        }
        setBalance(getBalance() - amount);
        System.out.println("Withdrawal Successful");
        System.out.println("Updated Balance : " + getBalance());
    }
    @Override
    public double calculateInterest() {
        System.out.println("Current Account does not earn interest.");
        return 0.0;
    }
    @Override
    public String toString() {

        return super.toString()
                + "\nInterest Rate   : " + INTEREST_RATE + "%"
                + "\nOverdraft Limit : " + OVERDRAFT_LIMIT
                + "\n-----------------------------";
    }
}