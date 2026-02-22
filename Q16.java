public class Q16 {

  
    // public static int maxSubArraySum(int[] arr) {
    //     int maxSoFar = arr[0];
    //     int maxEndingHere = arr[0];

    //     for (int i = 1; i < arr.length; i++) {
    //         // Either extend subarray or start new
    //         maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);

    //         // Update best result
    //         maxSoFar = Math.max(maxSoFar, maxEndingHere);
    //     }

    //     return maxSoFar;
    // }

    // public static void main(String[] args) {
    //     int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
    //     System.out.println("Largest sum subarray = " + maxSubArraySum(arr));
    // }



    
    public static void maxSubArraySum(int[] arr) {
        int maxSoFar = arr[0];
        int maxEndingHere = arr[0];

        int start = 0, end = 0, tempStart = 0;

        for (int i = 1; i < arr.length; i++) {
            // Decide whether to extend or start new
            if (arr[i] > maxEndingHere + arr[i]) {
                maxEndingHere = arr[i];
                tempStart = i;  // new subarray starts here
            } else {
                maxEndingHere += arr[i];
            }

            // Update global max
            if (maxEndingHere > maxSoFar) {
                maxSoFar = maxEndingHere;
                start = tempStart;
                end = i;
            }
        }

        // Print result
        System.out.println("Maximum sum = " + maxSoFar);
        System.out.print("Subarray = ");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        maxSubArraySum(arr);
    }
}






