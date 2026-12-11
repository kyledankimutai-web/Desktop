public class BankAccount {
  



    // Private attributes (Encapsulation)
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // Default constructor
    public BankAccount() {
        this.accountNumber = "NOT SET";
        this.accountHolder = "NOT SET";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // Parameterised constructor
    public BankAccount(String accountNumber,
                       String accountHolder,
                       String accountType,
                       double balance) {

        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0.0;
            System.out.println("Invalid initial balance. Balance set to zero.");
        }
    }

    // Getter methods
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // Setter methods
    public void setAccountNumber(String accountNumber) {
        if (accountNumber != null && !accountNumber.trim().isEmpty()
                && !accountNumber.equals("NOT SET")) {
            this.accountNumber = accountNumber;
        } else {
            throw new IllegalArgumentException(
                "Account number cannot be empty."
            );
        }
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()
                && !accountHolder.equals("NOT SET")) {
            this.accountHolder = accountHolder;
        } else {
            throw new IllegalArgumentException(
                "Account holder cannot be empty."
            );
        }
    }

    public void setAccountType(String accountType) {
        if (accountType != null &&
            (accountType.equalsIgnoreCase("Savings") ||
             accountType.equalsIgnoreCase("Current"))) {

            this.accountType = accountType;
        } else {
            throw new IllegalArgumentException(
                "Account type must be Savings or Current."
            );
        }
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful: Ksh " + amount);
        } else {
            System.out.println("Invalid deposit. Amount must be positive.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful: Ksh " + amount);
        }
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("\n------ BANK ACCOUNT DETAILS ------");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: Ksh " + balance);
        System.out.println("----------------------------------");
    }
}



