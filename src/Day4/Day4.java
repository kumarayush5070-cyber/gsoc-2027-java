package Day4;
import java.util.Scanner;

public class Day4 {
    public static void main(String[] args) {

        Scanner scanner  = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        /*
        If I write scanner.next(); so if I were to type in my full name with the
        first and last name seperated with the space we only get the first name
        next doesn't read any spaces.
         */

       System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("What is your gpa: ");
        double gpa = scanner.nextDouble();

        System.out.print("Are you a student? (true/false): ");
        boolean isstudent = scanner.nextBoolean();


        System.out.println("Hello! " + name);
        System.out.println("You are " + age + " years old");
        System.out.println("Your gpa is: + gpa");

        if(isstudent){
            System.out.println("You are enrolled");
        }
        else{
            System.out.println("You are Not enrolled");
        }

        scanner.close();
    }
}

        /*
                   COMMON ISSUES (nextline method)

         Scanner scanner = new scanner(System.in);
         int age = scanner.nextInt();

         System.out.println("Enter your age: ");
         int age = scanner.nextline();
         scanner.nextline();

         System.out.print("Enter your favorite color: ");
         String color = scanner.nextline();

         System.out.println("You are " + age + " years old");
         System.out.println(" you like the color " + color);

        */