import java.util.Scanner;

public class Test {
    
    public static void main(String[] args) {
        
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter Your Name: ");
            String name = sc.nextLine();

            if (!name.matches(name)) {
                System.out.println("Welcome, " + name + "!");
            } 
            else if(name.equals("Shakeeb")) {
                System.out.println("Welcome, Shakeeb!");
            }
                
            else {
               System.out.println("Access Denied: You are not Shakeeb.");
               Excepe.main(null);
            }

            sc.close();
        } 
    }