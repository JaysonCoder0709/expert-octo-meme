import java.util.Scanner;

public class SimpleClaculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.println("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.println("Choose operation: ");
        system.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        int choiec = sc.nextInt();

        double result = 0;

        switch (choice) {
            case 1:
                result = num1 + num2;
                System.out.println("Result = " + result);
                break;

            case 2:
                result = num1 - num2;
                System.out.println("Result = " + result);
                break;
                
            case 3:
                result = num1 * num2;
                System.out.prinln("Result = " + result);
                break;

            case 4:
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Results = " + result);                  
                } else {
                    System.out.println("Cannot divide by zero!")
                }
                break;

            default:
                System.out.println("Invalid choice");
        }

        sr.close();
    }
}