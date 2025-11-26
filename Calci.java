import java.util.Scanner;
public class Calci{
    public static void add(float a,float b) {
            float c=a+b;
            System.out.println("Addition: "+c);
        }

    public static void subtract(float a,float b) {
            float c=a-b;
            System.out.println("Subtraction: "+c);
        }

    public static void multiply(float a,float b) {
            float c=a*b;
            System.out.println("Multiplication: "+c);
        }

    public static void division(float a,float b) {
            if(b==0){
                System.out.println("ERROR! Division by zero is not allowed.");
                // return;
            }
            else{
                float c=a/b;
                System.out.print("Division: "+c);
            }
            
        }

    public static void runCalci(){
        try (Scanner sc = new Scanner(System.in))
        {
            while(true){
                System.out.println("\nSelect operation:");
                System.out.println("1. Addition");
                System.out.println("2. Subtraction");
                System.out.println("3. Multiplication");
                System.out.println("4. Division");
                System.out.println("5. Exit");
                System.out.println("Enter choice: ");
                int choice=sc.nextInt();
                if(choice==5) {
                        System.out.println("Exiting the calculator. Goodbye!");
                        System.exit(0);
                    }
                System.out.print("Enter the first number: ");
                float num1=sc.nextFloat();
                System.out.print("Enter the second number: ");
                float num2=sc.nextFloat();
                switch(choice) {
                    case 1 -> add(num1,num2);
                    case 2 -> subtract(num1,num2);
                    case 3 -> multiply(num1,num2);
                    case 4 -> division(num1,num2);
                    
                    default -> System.out.println("Invalid choice! Please select a valid operation.");
                }
            }
            
        }
        }

    public static void main(String args[]){
        runCalci();   
    }
}