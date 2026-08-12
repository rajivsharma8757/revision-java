import java.util.Scanner;
public class sumOfDigits {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the digits: ");
        int n = sc.nextInt();

        int sum = 0;
        
        while(n > 0){
            int digits = n % 10;
            sum =  sum + digits;
            n = n/10; 
            
        }
        System.out.println(sum);
        sc.close();
    }
    
}
