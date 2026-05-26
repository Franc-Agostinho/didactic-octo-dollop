import java.util.Scanner;

public class userInput {
    public static void main(String[] args) {
        // Creating a Scanner Object to read input from the user

        Scanner scanner = new Scanner(System.in);

        // Prompting the user name and age, and reading the input using the Scanner
        // Object
        System.out.print("Please enter your name: ");
        String name = scanner.nextLine(); // Reading and storing a line of text from the user
        System.out.println("Hello, " + name + "!"); // Outputting a greeting message to the user

        System.out.print("Please enter your age: ");
        int age = scanner.nextInt(); // Reading and storing an integer from the user
        System.out.println("You are " + age + " years old."); // Outputting the user's age

        // Closing the Scanner Object to prevent memory leaks
        scanner.close();
    }
}
