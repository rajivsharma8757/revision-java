import java.util.Scanner;
class pattern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter The  Pyramid in row number: ");
        int num = sc.nextInt();
        rightHalfPyramid( num);
        halfPyramid( num);
        lefttHalfPyramid( num);
        triangle(num);
        
        
        
        sc.close();
    }
    public static void rightHalfPyramid(int num){
        System.out.println("\t\tRight Half Pyramid");
        int i = 0;
        while(i < num){
            System.out.print("*");

            int j = 0;
            while(j<i){
                System.out.print(" *");
                j++;
            }
            System.out.println(" ");
            i++;
        }
    }

     public static void halfPyramid(int num){
        System.out.println(" \t\tHalf Pyramid");
        int i = num;
        while(i > 0){
            System.out.print("*");

            int j = 1;
            while(j<i){
                System.out.print(" *");
                j++;
            }
            System.out.println(" ");
            i--;
        }
    }

     public static void lefttHalfPyramid(int num){
        System.out.println("\t\tLeft Half Pyramid");

        int i = 0;
        while(i < num){
            
            //space
            int space = 0;
            while(space < num - i - 1){
                System.out.print("  ");
                space++;

            }

            //stars
            int j = 0;
            while(j <= i){
                System.out.print("* ");
                j++;
            }
            System.out.println();
            i++;
        }
    }
    
     public static void triangle(int num){
        System.out.println("\t\tTriangle");

        int i = 0;
        while(i < num){
            
            //space
            int space = 0;
            while(space < num - i - 1){
                System.out.print(" ");
                space++;

            }

            //stars
            int j = 0;
            while(j <= i){
                System.out.print("* ");
                j++;
            }
            System.out.println();
            i++;
        }
    }
}
