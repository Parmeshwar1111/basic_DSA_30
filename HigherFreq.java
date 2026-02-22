public class HigherFreq {

  public int HigherFrequncy(int[] arr) {

    int n = arr.length;
    int max = 0;
    int result = Integer.MAX_VALUE;

    for (int i = 0; i < n; i++) {
      int count = 0;

      for (int j = 0; j < n; j++) {
        if (arr[i] == arr[j]) {
          count++;
        }
      }
      System.out.println(arr[i] + "->" + count);
      if (count > max || (count == max && arr[i] < result)) {
        max = count;
        result = arr[i];
      }

    }
    return result;
  }

  public static void main(String[] args) {

    int[] arr = { 1, 2, 3, 3, 1, 1, 3, 4, 5, 6 };

    HigherFreq h1 = new HigherFreq();
    System.out.println(h1.HigherFrequncy(arr));

  }

}
