import java.util.Scanner;
public class multiplication {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Multliplication of Table" );
        System.out.print("Enter the number: ");
        int num = sc.nextInt();

        int i = 1;

        while(i <= 10){
            int mul = num * i;
            System.out.println(num + " x " + i + " = " + mul);
            i++;
        }
        sc.close();
    }
    
}
