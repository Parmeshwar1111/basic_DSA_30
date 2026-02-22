public class Q10 {
      

    public static void main(String[] args) {
        int num = 5;   // Example number
        long fact = 1; // Use long to avoid overflow for bigger numbers

        for (int i = 1; i <= num; i++) {
            fact =fact* i;
        }

        System.out.println("Factorial of " + num + " = " + fact);
    }


  
}

