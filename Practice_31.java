import java.util.Scanner;

public class Practice_31{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Please Enter The Number: ");
        int num = input.nextInt();
        int sum = Sum_of_Digits(num);
        System.out.println("Sum Of Digits: "+sum);
    }
    public static int Sum_of_Digits(int num){
        int sum = 0;
        while (num > 0){
            sum += num%10;
            num/=10;
        }

        return sum;
    }
}