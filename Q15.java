
import java.util.*;

public class Q15 {
//     public static void main(String[] args) {

//         int[] arr = {10, 20, 10, 50, 20, 40,30,40,50,60,70,80,90,90};
//         Arrays.sort(arr);

//         int[] temp = new int[arr.length];
//         int j = 0;

//         for (int i = 0; i < arr.length - 1; i++) {
//             if (arr[i] != arr[i + 1]) {
//                 temp[j++] = arr[i];
//             }
//         }
//         temp[j++] = arr[arr.length - 1];

//         // Print unique elements
//         System.out.println("Array without duplicates:");
//         for (int i = 0; i < j; i++) {
//             System.out.print(temp[i] + " ");
//         }
//     }
// }





    public static void main(String[] args) {

        int[] arr = {10, 20, 10, 30, 20, 40};

        // HashSet removes duplicates automatically
        Set<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        System.out.println("Array without duplicates:");
        System.out.println(set);
    }

}