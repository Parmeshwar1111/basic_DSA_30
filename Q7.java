 public class Q7 {
  
    public static void main(String[] args) {
        String str = "rara";
        String forward = "";
        String backward = "";

        // Loop 1 → build string from start to end
        for (int i = 0; i < str.length(); i++) {
            forward += str.charAt(i);
        }

        // Loop 2 → build string from end to start
        for (int i = str.length() - 1; i >= 0; i--) {
            backward += str.charAt(i);
        }

        // Compare both
        if (forward.equals(backward)) {
            System.out.println(str + " is a palindrome.");
        } else {
            System.out.println(str + " is not a palindrome.");
        }
    }



}



//two pointer  approach
// public class PalindromeCheck {
//     public static void main(String[] args) {
//         String str = "mama";

//         if (isPalindrome(str)) {
//             System.out.println(str + " is a palindrome.");
//         } else {
//             System.out.println(str + " is not a palindrome.");
//         }
//     }

//     public static boolean isPalindrome(String s) {
//         int left = 0;                  // start pointer
//         int right = s.length() - 1;    // end pointer

//         while (left < right) {
//             if (s.charAt(left) != s.charAt(right)) {
//                 return false; // mismatch → not palindrome
//             }
//             left++;
//             right--;
//         }
//         return true; // all matched
//     }
// }
