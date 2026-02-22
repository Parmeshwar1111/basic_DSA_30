import java.util.Arrays;


public class Q20 {


    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};

        int pos = 0; // position for next non-zero element

        // Step 1: Move all non-zero elements to the front
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[pos] = arr[i];
                pos++;
            }
        }

        // Step 2: Fill remaining positions with zeros
        while (pos < arr.length) {
            arr[pos] = 0;
            pos++;
        }

        // Print the result
        System.out.println("Array after moving zeros: " + Arrays.toString(arr));
    }
}

  

