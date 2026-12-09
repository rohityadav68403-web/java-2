
import java.util.Scanner;

public class ArraySearching {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Please Enter The Number: ");
        int num = input.nextInt();
        int[] arr ={23,65,89,98,78,87,4,5,69,86};
        boolean is_found = is_found(arr,num);
        if(is_found){
            System.out.println("Your Numbers is Found");
        }
        else {
            System.out.println("your Numbers is Not Found");
        }


    }
    public static boolean is_found(int arr[],int num){
        int index = 0;
        while (index < arr.length){
            if(arr[index] == num){
                return true;

            }
            index++;
        }
        return false;
    }
}