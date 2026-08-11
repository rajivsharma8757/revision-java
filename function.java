public class function {
    public static void main(String[] args){
        pattern();
        // greeting();
        // maanu();

    }
    public static void pattern(){
		// System.out.println("    *");
		// System.out.println("   **");
		// System.out.println("  ***");
		// System.out.println(" ****");
		// System.out.println("*****");
        int rows = 0;
        while(rows < 5){
            System.out.print("*");

            int i = 0;
            while(i < rows){
                System.out.print(" *");
                i++;

            }
             System.out.println(" ");
            rows++;
        }

    }
    public static void greeting(){
		System.out.println(" ****");
		System.out.println("*****");
		System.out.println("  ***");
		System.out.println("   **");
        System.out.println("    *");

    }
    private static void maanu(){
        System.out.println("I Love You Maanu");
    }
    
}
