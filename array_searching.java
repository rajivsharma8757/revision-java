import java.util.Scanner;
public class array_searching {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = {55,6,22,38,98,4,2,6,5,8,9,77,44,11,28,33,49};
        System.out.println("Wellcome the Array Searching");
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        boolean issearch =  issearch(arr,num);
        if(issearch){
            System.out.println("Your number is found in array");
        }
        else{
            System.out.println("Your number is not found in array");
        }
    }

    public static boolean issearch(int[] arr, int num){
        int index = 0;
        while(index < arr.length){
            if(arr[index] == num){
                return true;
            }
            index++;

        }
        return false;
    }
    
}
