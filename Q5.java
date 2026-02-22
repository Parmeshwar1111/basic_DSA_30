// Print the Fibonacci sequence up to N terms.

public class Q5 {

  public static void main(String[] args) {
    
    int value=fibonacci(10);
    System.out.println("value"+value);

  }

  static int fibonacci(int n) {

    int first = 0;
    int second = 1;
    int third = 0;

    for (int i = 0; i <= n; i++) {
      System.out.println(first);
      third = first + second;
      first = second;
      second = third;

    }

    return first;

  }

}
