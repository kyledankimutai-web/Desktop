public class Main {
    public static void main(String[] args) {

        System.out.println("Welcome to my OOP Java project!");

        String studentName = "Your Name";
        int age = 20;
        double marks = 85.5;

        System.out.println("Name: " + studentName);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);

        if (marks >= 50) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }

        // First account using the default constructor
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
    }
}

