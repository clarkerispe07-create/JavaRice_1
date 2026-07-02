import java.util.Scanner;

public class ArithmeticOperations {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int num1;
        int num2;

        System.out.print("Enter your first number: ");
         num1 = scanner.nextInt();

          System.out.print("Enter your second number: ");
         num2 = scanner.nextInt();


         int sum = num1 + num2;
         int difference = num1 - num2;
         int multiplication = num1 * num2;

         System.out.println();
          System.out.println("The Sum is: " + sum);
          System.out.println("The Difference is: " + difference);
          System.out.println("The Product is: " + multiplication);
          
         
         if(num2 != 0){
            double division = num1 / num2;
            System.out.println("The Quotient is: " + division);
         }else{
            System.out.println("The Quotient is: Cannot divide by zero");
         }
        

         

        
          scanner.close();
        

    }
}
