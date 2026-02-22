public class Q25 {

  
    public static void main(String[] args) {
        String str = "ssaawwiss";
        char result = '-';
 
        for (int i = 0; i < str.length(); i++) {
            boolean unique = true;
            for (int j = 0; j < str.length(); j++) {
                if (i != j && str.charAt(i) == str.charAt(j)) {
                    unique = false;
                    break;
                }
            }
            if (unique) {
                result = str.charAt(i);
                break;
            }
        }

        if (result != '-') {
            System.out.println("First non-repeating character: " + result);
        } else {
            System.out.println("No non-repeating character found.");
        }
    }
}

  

