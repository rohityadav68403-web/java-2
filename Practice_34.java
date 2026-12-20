import java.util.Scanner;

public class Practice_34 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Please Enter The First Number: ");
        int a = input.nextInt();
        System.out.println("Please Enter The Second Number: ");
        int b = input.nextInt();
        System.out.println("Please Enter The Third Number: ");
        int c = input.nextInt();
        System.out.println("Please Enter The Forth Number: ");
        int d = input.nextInt();
        System.out.println("Perimeter of rectangle: "+(a+b+c+d));
    }
}