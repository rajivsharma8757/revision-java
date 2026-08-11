import java.util.Scanner;
public class grade {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the your marks: ");
        double marks = sc.nextInt();

        if( marks >= 90){
            System.out.println("Congrates Your Grade A");

        }
        else if(marks >= 75){
            System.out.println("Congrates Your Grade B");
        }
        else if(marks >= 60){
            System.out.println("Congrates Your Grade C");
        }
        else if(marks >= 30 ){
            System.out.println("Congrates Your Grade D & F");
        }
        else{
            System.out.println("Congrates You are fail");
        }
        sc.close();

    }
}
