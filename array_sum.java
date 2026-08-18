import java.util.Scanner;
public class array_sum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] num = new int[3];
        System.out.print("Enter the 3 number: ");

        int i = 0;
        while(i < num.length){
            num[i] = sc.nextInt();
            i++;
        }
        int sum = 0;
         i = 0;
        while(i < num.length){
            sum = sum + num[i];
            i++;
            
        }
        int average = sum / 3;
        System.out.print("Sum of Average: " + average); 
        sc.close();
        
        
    }
    
}
