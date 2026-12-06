
import java.util.Scanner;

public class Practice_32 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Please Enter The First Number: ");
        int a = input.nextInt();

        System.out.print("Please Enter The Second Number: ");
        int b = input.nextInt();

        int lcm = LCM(a, b);

        System.out.println("LCM of Two Numbers: " + lcm);
    }

    public static int LCM(int a, int b) {

        int i = 1;

        while (i <= b) {

            int factor = a * i;

            if (factor % b == 0) {
                return factor;
            }

            i++;
        }

        return 0;
    }
}
