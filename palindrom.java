import java.util.Scanner;
public class palindrom {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        if(ispalindrom(num)){
            System.out.println("Your Number is Palindrom");
        }
        else{
            System.out.println("Your Number is not Palindrom");
        }
        sc.close();
    }
    public static boolean ispalindrom(int num){
        int original = num;
        int palindrom = 0;
        while( num > 0){
            int digit = num % 10;
            palindrom = palindrom * 10 + digit;
            num /= 10;

        }
        return original == palindrom;
    }
    
}
