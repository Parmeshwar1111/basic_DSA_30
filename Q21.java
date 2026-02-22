public class Q21 {
 
    public static void main(String[] args) {
        int n = 25; // test number
        boolean isPerfectSquare = false;

        for (int i = 1; i * i <= n; i++) { // only go till sqrt(n)
            if (i * i == n) {
                isPerfectSquare = true;
                break;
            }
        }

        if (isPerfectSquare) {
            System.out.println(n + " is a perfect square.");
        } else {
            System.out.println(n + " is not a perfect square.");
        }
    }
}

