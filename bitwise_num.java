import java.util.Scanner;
public class bitwise_num {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter The Number: ");
        int num = sc.nextInt();

        if((num & 1 ) == 0){
            System.out.print("The Number is even ");


        }
        else{
            System.out.print("The Number is odd ");
        }
        sc.close();
       
    }
    
}
