public class SavingsAc extends Account {
    private final double INTEREST_RATE = 4.5;
    public SavingsAc() {
        super();
    }
    public SavingsAc(long accountNumber,
                          Customer customer,
                          double balance) {

        super(accountNumber, customer, balance, "Savings");
    }
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
        }
        if (getBalance() - amount < MIN_BALANCE) {
            System.out.println(
                    "Minimum balance of ₹" + MIN_BALANCE + " must be maintained.");
        }
        setBalance(getBalance() - amount);
        System.out.println("Amount to be Withdrawn: " + amount);
        System.out.println("Withdrawal Successful");
        System.out.println("Updated Balance : " + getBalance());
    }
    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE / 100;
    }
    @Override
    public String toString() {
        return super.toString() + "Interest rate calculated Successfully";
    }
}