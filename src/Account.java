public abstract class Account implements BankOperations {
    private long accountNumber;
    private Customer customer;
    private double balance;
    private String accountType;
    protected static final double MIN_BALANCE = 1000.0;
    public Account() {
    }
    public Account(long accountNumber, Customer customer,
                   double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = balance;
        this.accountType = accountType;
    }
    public long getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }
    public Customer getCustomer() {
        return customer;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public String getAccountType() {
        return accountType;
    }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
        }
        System.out.println("Deposit Amount: "+ amount);
        System.out.println("Deposit Successful ");
        balance += amount;
        System.out.println("Updated Balance : " + balance);
    }
    public void deposit(double amount, String remarks) {
        deposit(amount);
        System.out.println("Remarks : " + remarks);
    }
    @Override
    public void checkBalance() {
        System.out.println("Current Balance : " + balance);
    }
    @Override
    public abstract void withdraw(double amount);
    public abstract double calculateInterest();
    @Override
    public String toString() {
        return ( "\nCustomer ID      : " + customer.getCustomerId() +
                "\nCustomer Name    : " + customer.getCustomerName() +
                "\nAccount Number   : " + accountNumber +
                "\nAccount Type     : " + accountType +
                "\nBalance          : " + balance +"\n" );
    }
}