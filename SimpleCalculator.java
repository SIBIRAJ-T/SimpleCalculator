import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter No 1: ");
        double num1 = sc.nextDouble(); 
        System.out.println("Enter No 2: ");
        double num2 = sc.nextDouble();

        System.out.println("Enter operator (+, -, *, /, %): ");
        char operator = sc.next().charAt(0); 

        double result; 

        if (operator == '+') {
            result = num1 + num2;
        } else if (operator == '-') {
            result = num1 - num2;
        } else if (operator == '*') {
            result = num1 * num2;
        } else if (operator == '/') {
            if (num2 != 0) { 
                result = num1 / num2;
            } else {
                System.out.println("Error: Division by zero is not allowed.");
                sc.close();
                return; 
            }
        } else if (operator == '%') {
            result = num1 % num2;
        } else {
            System.out.println("Invalid operator!");
            sc.close();
            return;
        }

        System.out.println("Result: " + result);
        sc.close(); 
    }
}
