import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int sum = 0;
        int number;

         System.out.print("Enter a number (0 to stop): ");
            number = scanner.nextInt();
        
        while (number !=0) {
              sum += number;


            System.out.print("Enter a number (0 to stop): ");
            number = scanner.nextInt();
            
        
           
        }
        
        System.out.println("The sum is: " + sum);
        
        scanner.close();
    }
}