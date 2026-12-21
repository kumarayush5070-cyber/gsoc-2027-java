package Day3;

import java.net.SocketTimeoutException;
import java.sql.SQLOutput;

public class day3CheckIN{
    public static void main(String[] args){

        // ❎ variable = A reusable container for a value.
        //                A variable behaves as if it was the value it contains.

        // 🟥 Primitive = simple value stored directly in memory (stack)
        // 🟦 Reference = memory address (stack) that points to the (heap)

        // 🟥 Primitive vs 🟦 Reference
        //    ---------       ---------
        //    int               string
        //    double            array
        //    char              object
        //    boolean

        // 2 Steps to creating a variable
        // -------------------------------
        // 1. declaration
        // 2. assignment

        int age = 19;
        int year = 2026;
        int quantity = 1;

        double price = 1999.99;
        double gpa = 3.5;
        double temperature = -12.5;

        System.out.println("$" + price);

        char grade = 'A';
        char symbol = '!';
        char currency = '$';

        System.out.println(currency);

        boolean isStudent = true;
        boolean forSale = true;
        boolean isOnline = true;

        String name = "AYUSH KUMAR";
        String food = "pizza";
        String email = "ayush123@gmail.com";
        String car = "Mustang";
        String color = "red";

        System.out.println("Hello! " + name + ".");
        System.out.println("You are " + age + " years old.");
        System.out.println("Your gpa is: " + gpa + ".");
        System.out.println("Your average letter grade is: " + grade);

        System.out.println("Your choice is a " + color + " " + year + " " + car + ".");
        System.out.println("The price is: " + currency + price);

       if(forSale){
           System.out.println("There is a " + car + " " + " for sale.");
       }
       else{
           System.out.println("The " + car + " " + " is not for sale.");
       }

        }

    }
           // Revision draft: keeping practice variables & if/else branches
