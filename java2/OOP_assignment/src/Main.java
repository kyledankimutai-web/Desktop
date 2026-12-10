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
    }
}