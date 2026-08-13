import java.util.Scanner;
public class armstrong {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        //boolean isarmastrong = isarmstron(n);
        if(isarmstrong(n)){
            System.out.print("Your Number is Armstrong");

        }
        else{
            System.out.print("Your Number is not Armstrong");
        }
        
        sc.close();
    }
    public static boolean isarmstrong(int n){
        int original = n;
        int arm = 0;
        while(n > 0){
            int digit = n % 10;
            arm = arm + ( digit * digit * digit);
            n /= 10;
        } 
        return original == arm;
    }

}
