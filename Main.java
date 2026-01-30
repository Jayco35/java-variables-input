import java.util.Scanner;

public class VariablePractice {
    public static void main(String[] args) {

        // 1. Declare a String variable called name and assign a value
        String name = "Jay";

        // 2. Declare an integer variable called age and assign a value
        int age = 25;

        // 3. Declare a character variable called theCharacter and assign a value
        char theCharacter = 'J';

        // 4. Declare a double variable called interestRate and assign a value
        double interestRate = 3.75;

        // 5. Display the values of each variable
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Character: " + theCharacter);
        System.out.println("Interest Rate: " + interestRate);

        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // 6. Retrieve a value from the user and store it in userInput
        System.out.print("Enter any value: ");
        String userInput = scanner.nextLine();

        // 7. Declare a String variable called theName with no initial value
        String theName;
        System.out.print("Enter your name: ");
        theName = scanner.nextLine();

        // 8. Declare an integer variable called theAge and assign user input
        System.out.print("Enter your age: ");
        int theAge = scanner.nextInt();

        // 9. Blink calculation
        int blinks = 200;
        int minutes = 7;
        double blinksPerMinute = (double) blinks / minutes;

        System.out.println("Blinks per minute: " + blinksPerMinute);

        // 10. Account balance with two decimal places
        System.out.print("Enter your account balance: ");
        double accountBalance = scanner.nextDouble();

        System.out.printf("Account Balance: %.2f%n", accountBalance);


        scanner.close();
