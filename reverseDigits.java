import java.util.Scanner;
class reverseDigits {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        int result = reverseDigit(num);
        System.out.print("Reverse Number is: " + result);
        sc.close();
    }
    public static int reverseDigit(int num){
        int reverse = 0;
        while(num > 0){
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num /= 10;
        }
        return reverse;
    }
    
}
