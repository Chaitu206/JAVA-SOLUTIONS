import java.util.*;
public class Q03{
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter the amount: ");
         double amount = sc.nextDouble();
         if (amount > 1000){
             System.out.println("Discount is available");
         } else {
             System.out.println("Discount is not available");
         }
    }
}