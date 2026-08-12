import java.util.Scanner;

class primeNumber {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number: ");
    int num = sc.nextInt();
    boolean isprime = isprime(num);
    if(isprime){
        System.out.print("Your number is prime");
    }
    else{
        System.out.print("Your number is not prime");
    }
    sc.close();



    }
    public static boolean isprime(int num){
        int i = 2;
        while(i < num){
            if(num % i == 0){
                return false;
            }
            i++;
        }
        
        return true;
    }
    
}
