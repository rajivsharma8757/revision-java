import java.util.Scanner;
public class license {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the your age: ");
        int age = input.nextInt();

        if(age>20){
            System.out.println("You are  also Eligible to license");
        }
        else if(age >= 18){
            System.out.println("Your are now Eligible to license ");
        }
        else{
            System.out.println("Beta cycle chalao");

        }
        input.close();
    }
}
