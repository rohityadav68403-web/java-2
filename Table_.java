import java.util.Scanner;

public class Table_ {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please Enter The Number: ");
        int num = input.nextInt();
        readNumber(num);
    }

    static void readNumber(int num) {
        int i = 1;
        while (i <= 10){
            System.out.println("Tables: "+(num * i));
            i++;
        }

    }
}