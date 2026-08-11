import java.util.Scanner;
public class bitwise {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number's (A & B): ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Calculation Start");

        int c = a & b;
        System.out.println(c);//1. AND (&)
        int d = a | b;
        System.out.println(d);//2. OR (|)
        int e = a ^ b;
        System.out.println(e);//3. XOR (^)
        int f = ~a;
        int g = ~ b;
        System.out.println(f);
        System.out.println(g);//4. NOT (~)
        int h = a << 1;
        System.out.println(h);//5. Left Shift (<<)
        int i = a >> 2;
        System.out.println(i);//6. Right Shift (>>)


        System.out.println("Calculation end");

        sc.close();

    }
    
}


// Bitwise Operators (Java)
// Operator	Name	Rule	Example
// &	AND	दोनों बिट 1 हों तभी 1	12 & 13 = 12
// |	OR	किसी एक बिट में 1 हो तो 1	12 | 13 = 13
// ^	XOR	दोनों बिट अलग हों तो 1	12 ^ 13 = 1
// ~	NOT	सभी बिट उलट देता है	~12 = -13
// <<	Left Shift	बिट्स को बाएँ खिसकाता है (×2)	12 << 1 = 24
// >>	Right Shift	बिट्स को दाएँ खिसकाता है (÷2)	12 >> 1 = 6
