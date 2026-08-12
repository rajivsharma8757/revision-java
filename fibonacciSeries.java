import java.util.Scanner;
public class fibonacciSeries {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        fibonacci(n);
        sc.close();
    }
    public static void fibonacci(int n){
        int a = 0;
        int b = 1;

        int i = 1;
        while(i <= n){
            System.out.print(a + " ");
            int c =  a + b;
            a = b;
            b = c;
            i++;
        }
    }
}