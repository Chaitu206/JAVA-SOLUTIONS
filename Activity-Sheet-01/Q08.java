import java.util.*;
public class Q08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = Math.abs(sc.nextInt());
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;
            sum += digit;
            num /= 10;
        }
        if (sum % 2 == 0) {
            System.out.println("Special Number");
        } else {
            System.out.println("Not a Special Number");
        }
    }
}