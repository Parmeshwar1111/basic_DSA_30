// maxvalue

public class Q1 {
    
static  int max = 0;

  public static void main(String[] args) {
    int arr[] = { 12, 11, 10, 44, 13 };
    int value = maxvalue(arr);
    System.out.println(value);
  }

  static int maxvalue(int arr[]) {
    
    for (int num : arr) {
      if (num > max) {
        max = num;

      }
      
    }

    return max;
  }
}
