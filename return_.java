import java.util.Scanner;

public class return_ {
    static void main() {
        Greeting();
        int a = readNumber();
        int b = readNumber();
        int sum = a+b;
        System.out.println(sum);
    }

    static int readNumber() {
        Scanner input = new Scanner(System.in);
        System.out.print("Please Enter The First Number: ");
        int Number = input.nextInt();
        return Number;



    }

    static void Greeting() {
        System.out.println("Good Morning Rohit Yadav");

    }
}