
public class RepeatAndMissing {
    public static int[] findNumbers(int[] nums) {
        int n = nums.length;
        boolean[] visited = new boolean[n+1];
        int repeated = -1, missing = -1;

        // Step 1: Find repeated number
        for (int num : nums) {
            if (visited[num]) {
                repeated = num; // already seen → repeated
            } else {
                visited[num] = true;
            }
        }

        // Step 2: Find missing number
        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                missing = i;
                break;
            }
        }

        return new int[]{repeated, missing};
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 2, 5, 3};
        int[] result = findNumbers(arr);
        System.out.println("Repeated = " + result[0] + ", Missing = " + result[1]);
    }
}
