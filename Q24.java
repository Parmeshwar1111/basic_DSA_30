public class Q24 {
  
    public static void main(String[] args) {
        int binary = 1011; // input binary as integer
        int decimal = 0, base = 1; // base = 2^0 initially

        while (binary > 0) {
            int lastDigit = binary % 10;   // extract last binary digit
            decimal += lastDigit * base;   // multiply by power of 2
            base *= 2;                     // increase power of 2
            binary /= 10;                  // remove last digit
        }

        System.out.println("Decimal = " + decimal);
    }
}

  

