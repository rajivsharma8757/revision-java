import java.util.Scanner;
public class addition {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The Number: ");
        int n = sc.nextInt();

        int sum = 0;
        int i = 1;
        while(i <= n){
            if(i % 2 !=0){
                sum += i;
            }
            i++;
        }
        System.out.println("Total Odd NUmber value: "+sum);
        sc.close();
    }
    
}
