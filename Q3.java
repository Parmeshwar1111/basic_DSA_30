// Reverse a given string

public class Q3 {
  
  public static void main(String[] args) {
    String str="parmeshwar";

    for (int i = str.length()-1; i >=0; i--) {

      char reverse=str.charAt(i);
      System.out.print(reverse);
    }
    
  }


}
