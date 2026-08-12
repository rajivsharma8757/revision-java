import java.util.Scanner;
public class lcm {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int x = a;
        int y = b;
        //GCD
        while(y != 0){
            int remender = x % y;
            x = y;
            y = remender;
        }
        //LCM
        int gcd = x;
        int result = ( a * b) / gcd;
        System.out.println( "LCM: "+result);
        sc.close();

    }
    
}
