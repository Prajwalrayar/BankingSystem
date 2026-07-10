public class BankingApplication {

    public static void main(String[] args) {
        Customer customer = new Customer("C101", "Rahul Sharma");
        System.out.println("Customer Registered Successfully");
        // Runtime Polymorphism
        Account account = new SavingsAc(
                100101,
                customer,
                50000
        );
        System.out.println("Account Created Successfully");
        try {
            account.deposit(5000);
            account.deposit(2000);
            account.withdraw(3000);
            account.calculateInterest();
            System.out.println("--------------------------------");
            System.out.println(account);
            System.out.println("Account Details Displayed Successfully");
            System.out.println();

        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}