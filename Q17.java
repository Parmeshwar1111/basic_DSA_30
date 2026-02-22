

public class Q17 {



//   public static void main(String[] args) {
//         int num = 153;
//         int original = num;
//         int sum = 0;

//         // Step 1: count digits
//         int n = String.valueOf(num).length();

//         // Step 2: extract each digit and raise to power n
//         while (num > 0) {
//             int digit = num % 10;       // get last digit
//             sum += Math.pow(digit, n); // add digit^n
//             num /= 10;                  // remove last digit
//         }

//         // Step 3: compare
//         if (sum == original) {
//             System.out.println(original + " is an Armstrong number");
//         } else {
//             System.out.println(original + " is NOT an Armstrong number");
//         }
//     }
  

 public static void main(String[] args) {
    
        int num=121;
    
        int originalNum = num;

        // Step 1: Find number of digits
        int digits = 0;
        int temp = num;
        while (temp != 0) {
            digits++;
            temp /= 10;
        }

        // Step 2: Calculate sum of digits^digits
        int sum = 0;
        temp = num;
        while (temp != 0) {
            int digit = temp % 10;           // extract last digit
            sum += Math.pow(digit, digits);  // raise to power of digits and add
            temp /= 10;                       // remove last digit
        }

        // Step 3: Compare with original number
        if (sum == originalNum) {
            System.out.println(num + " is an Armstrong number.");
        } else {
            System.out.println(num + " is NOT an Armstrong number.");
        }
    }



}
