import java.util.Scanner;
public class threeLargest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number(a,b&c): ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        
        if(a >= b && a >= c ){
            System.out.println("Largest number A = : "+ a);
        }
        else if(b >= a && b >= c){
            System.out.println("Largest number B =: "+b);
        }
        else{
            System.out.println("Largest number C = : "+c);
        }
        sc.close();
    }
    
}
