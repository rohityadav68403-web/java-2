
import java.util.Scanner;

public class Practice_33 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Please Enter The First Number: ");
        int a = input.nextInt();

        System.out.print("Please Enter The Second Number: ");
        int b = input.nextInt();

        int gcd = GCD(a, b);

        System.out.println("GCD of The Numbers is: " + gcd);
    }

    static int GCD(int First, int Second) {

        int gcd = 1;
        int i = 2;
        int least = least(First, Second);

        while (i <= least) {

            if (First % i == 0 && Second % i == 0) {
                gcd = i;
            }

            i++;
        }

        return gcd;
    }

    static int least(int num1, int num2) {

        if (num1 < num2) {
            return num1;
        } else {
            return num2;
        }
    }
}
