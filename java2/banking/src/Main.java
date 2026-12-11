public class Main {
    public static void main(String[] args) {

      
      


        BankAccount account1 = new BankAccount();

        account1.setAccountNumber("ACC001");
        account1.setAccountHolder("John Kamau");
        account1.setAccountType("Savings");

        // Second account using the parameterised constructor
        BankAccount account2 = new BankAccount(
            "ACC002",
            "Mary Wanjiku",
            "Current",
            20000
        );

        // Display account details
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}

