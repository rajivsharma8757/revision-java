import java.util.Scanner;
public class returns {
    public static void main(String[] args){
        int a = addition() + 1;
        int b = addition() + 3;

        int sum = a + b;
        System.out.println("Total sum = " + sum);
        
        
    }
    public static int addition(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = sc.nextInt();
        return number;

    }
    
    
}
