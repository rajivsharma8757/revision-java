import java.util.Scanner;
public class person {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Age: ");
        int age = sc.nextInt();

        if(age > 0){
            System.out.println("You are Child");
        }
        else if(age > 13){
            System.out.println("You are Teen person");
        }
        else if(age > 20){
            System.out.println("You are Adult person");
        }
        else if(age > 60){
            System.out.println("You are Senior person");
        }
        else{
            System.out.println("Null");
        }
        sc.close();

    }
    
}
