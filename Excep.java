import java.util.Scanner;
public class Excep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two integers: ");
        String x[] = new String[5];
        try {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int result = a / b;
            System.out.println("Result: " + result);
        } 
        /*catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } */
        catch (Exception e) {
            System.out.println("Error: Invalid input. Please enter integers only.");
            Excep.main(null);
    }
        sc.close();
    }   
}
