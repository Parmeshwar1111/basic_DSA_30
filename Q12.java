// Count the frequency of elements in an array.

import java.util.Arrays;

public class Q12 {
  public static void main(String[] args) {
    int arr[]={1,2,2,1,3,4,5,4,5};
      
    Arrays.sort(arr);

    int n =arr.length; //9
    int count =1;

    for (int i = 1; i < n; i++) {
      if(arr[i]==arr[i-1]){
        count++;
      }
      else {
                // element changed, print the previous one
                System.out.println(arr[i - 1] + " -> " + count);
                count = 1; // reset count for new element
            }
    }
    System.out.println(arr[n - 1] + " -> " + count);
  }

}
