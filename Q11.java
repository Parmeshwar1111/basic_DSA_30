// Merge two sorted arrays into one.



public class Q11 {

  public static void main(String[] args) {
    
        int[] arr1 = {1, 3, 5, 11};
        int[] arr2 = {2, 10, 12, 22};

        int n = arr1.length;
        int m = arr2.length;

        int[] merged = new int[n + m];

        int i = 0, j = 0, k = 0;

        // Merge while both arrays have elements
        while (i < n && j < m) {
            if (arr1[i] < arr2[j]) {
                merged[k++] = arr1[i++];
            } else {
                merged[k++] = arr2[j++];
            }
        }
         // Copy remaining elements from arr1
        while (i < n) {
            merged[k++] = arr1[i++];
        }

        // Copy remaining elements from arr2
        while (j < m) {
            merged[k++] = arr2[j++];
        }

        System.out.print("Merged Array: ");
        for (int x : merged) {
            System.out.print(x + " ");
        }
  }
}
