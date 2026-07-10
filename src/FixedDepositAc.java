public class FixedDepositAc extends Account {
    private final double INTEREST_RATE = 7.5;
    private int lockPeriod;
    private boolean matured;
    public FixedDepositAc() {
        super();
    }
    public FixedDepositAc(long accountNumber,
                               Customer customer,
                               double balance,
                               int lockPeriod,
                               boolean matured) {

        super(accountNumber, customer, balance, "Fixed Deposit");

        this.lockPeriod = lockPeriod;
        this.matured = matured;
    }
    public int getLockPeriod() {
        return lockPeriod;
    }
    public void setLockPeriod(int lockPeriod) {
        this.lockPeriod = lockPeriod;
    }
    public boolean isMatured() {
        return matured;
    }
    public void setMatured(boolean matured) {
        this.matured = matured;
    }
    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
        }

        // Withdrawal allowed only after maturity
        if (!matured) {
            System.out.println("Withdrawal not allowed before maturity.");
        }

        if (amount > getBalance()) {
            System.out.println("Insufficient Balance.");
            return;
        }

        setBalance(getBalance() - amount);

        System.out.println("Withdrawal Successful");
        System.out.println("Updated Balance : " + getBalance());
    }
    @Override
    public double calculateInterest() {

        double interest =
                (getBalance() * INTEREST_RATE * lockPeriod) / 100;

        System.out.println("Interest Calculated Successfully");
        System.out.println("Interest Amount : " + interest);

        return interest;
    }
    @Override
    public String toString() {

        return super.toString()
                + "\nInterest Rate   : " + INTEREST_RATE + "%"
                + "\nLock Period     : " + lockPeriod + " Years"
                + "\nMatured         : " + matured
                + "\n-----------------------------";
    }
}