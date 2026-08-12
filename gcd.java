import java.util.Scanner;
public class gcd {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int x = sc.nextInt();
        int y = sc.nextInt();

        while(y != 0){
            int remender = x % y;
            x = y;
            y = remender;
        }
        System.out.println("GCD: " + x);
        sc.close();
    }
    
}
