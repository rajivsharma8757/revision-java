import java.util.Scanner;
public class ticket {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the age: ");
        int age  = sc.nextInt();
        System.out.println("Your are Female (True / False): ");
        Boolean isFemale = sc.nextBoolean();

        if(age<5){
            System.out.println("You Got 75% discount");
        }
        else if(isFemale){
            System.out.println("You got 50% discount");
        }
        else if(age > 60 && !isFemale){
            System.out.println("You got 25% discount");
        }
        else{
            System.out.println("not available discount");
        }
        sc.close();
    }
    
}
