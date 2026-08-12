import java.util.Scanner;
public class factorial {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        int result = facto(n);
        System.out.println("Result: "+ result);
        
        sc.close();
    }
    public static int facto(int n){
        int fact = 1;
        int i = 1;
        while(i <= n){
            fact *= i;
            i++;
        }
        return fact;
    }
    
}
