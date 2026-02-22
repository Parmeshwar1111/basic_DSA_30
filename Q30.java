public class Q30 {


    public static int findMajorityElement(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int count = 0;

            // Count frequency of arr[i]
            for (int j = 0; j < n; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            // Check if it's majority
            if (count > n / 2) {
                return arr[i];
            }
        }

        return -1; // No majority element
    }

    public static void main(String[] args) {
        int[] arr1 = {3, 3, 4, 2, 3, 3, 5};
        int[] arr2 = {1, 2, 3, 4};

        System.out.println("Majority element in arr1: " + findMajorityElement(arr1)); // 3
        System.out.println("Majority element in arr2: " + findMajorityElement(arr2)); // -1
    }
}

  

