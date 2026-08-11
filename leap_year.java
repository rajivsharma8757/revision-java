import java.util.Scanner;
public class leap_year {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Year: ");
        double year = sc.nextInt();

        if((year % 4 == 0 && year % 100 !=0) || (year % 400 == 0)){
            System.out.println(year + "\tis leap year");
        }
        else{
            System.out.println(year + "\tis not leap year");
        }
        sc.close();
    }
    
}
