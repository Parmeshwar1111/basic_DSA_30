public class Q19 {
 
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 2, 3,4};
        int[] arr2 = {2, 2, 4, 6,8,4,2,1};

        System.out.print("Intersection: ");

        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    System.out.print(arr1[i] + " ");
                    // arr2[j] = Integer.MIN_VALUE; // mark as used
                    break; // move to next element in arr1
                }
            }
        }
    }
}

  

