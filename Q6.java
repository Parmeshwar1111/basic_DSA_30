// Find the second largest element in an array.

public class Q6 {

  public static void main(String[] args) {
    int arr[] = { 12, 41, 13, 55, 61, 44, 58 };

    int value = secmax(arr);
    System.out.println(value);

  }

  static int secmax(int[] arr) {

    int max = 0, secondmax = 0;

    for (int i = 0; i < arr.length; i++) {
      if (arr[i] > max) {
        secondmax = max;
        max = arr[i];

      } else if ( arr[i] >secondmax  && arr[i]<max) {
        secondmax = arr[i];
      }

    }

    return secondmax;

  }

}
