
// Count the number of even and odd numbers in a list.

public class Q2 {

  public static void main(String[] args) {
    int arr[] = { 12, 11, 10, 44, 13, 114, 66, 77, 82 };
    // count(arr);
    int li[] =  count(arr) ;
    System.out.println("evencount" + li[0]);
    System.out.println("oddcount" + li[1]);

  }

  // static void count(int arr[]) {
  // int evencount = 0;
  // int oddcount = 0;

  // for (int val : arr) {
  // if (val % 2 == 0) {
  // evencount++;
  // } else {
  // oddcount++;
  // }

  // }
  // System.out.println("Even numbers: " + evencount);
  // System.out.println("Odd numbers: " + oddcount);

  // }
  // }

  static int[] count(int arr1[]) {
    int evencount = 0;
    int oddcount = 0;

    for (int val : arr1) {
      if (val % 2 == 0) {
        evencount++;
      } else {
        oddcount++;
      }

    }

    return new int[] { evencount, oddcount };

  }
}