import java.util.Scanner;

public class Sweping{
    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        System.out.print("Please Enter The First Number: ");
        int a = input.nextInt();
        System.out.print("Please Enter The Second Number: ");
        int b = input.nextInt();
        int c = a;
        a = b;
        b = c;
        System.out.println("Value of First : " + a);
        System.out.println("Value of Second: " + b);
    }
}