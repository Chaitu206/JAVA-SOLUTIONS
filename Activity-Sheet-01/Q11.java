import java.util.*;
public class Q11_final {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        System.out.println("Enter an operation:");
        System.out.println("Addition : +");
        System.out.println("Subtraction : -");
        System.out.println("Multiplication : *");
        System.out.println("Division : /");
        char op = sc.next().charAt(0);
        if (op == '+') {
            System.out.println("Result: " + (a + b));
        }
        else if (op == '-') {
            System.out.println("Result: " + (a - b));
        }
        else if (op == '*') {
            System.out.println("Result: " + (a * b));
        }
        else if (op == '/') {
            if (b != 0) {
                System.out.println("Result: " + (a / b));
            }
            else {
                System.out.println("Cannot divide by zero");
            }
        }
        else {
            System.out.println("Invalid operation");
        }
        sc.close();
    }
}