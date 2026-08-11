import java.util.Scanner;
public class addition {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The Number: ");
        int n = sc.nextInt();

        int i = 1;
        if((n & 1)==0){
            System.out.println(" even num");

        }
        else{

        //while(n % 2 != 0){
            int sum = i + n;
            System.out.println(sum);
           // i++;
       // }
    }
    }
    
}
