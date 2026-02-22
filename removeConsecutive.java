public class removeConsecutive {

public String removeConsecutiveCharacter(String s){
if(s.length() ==0) return s;

  int n=s.length();

StringBuilder str=new StringBuilder();
str.append(s.charAt(0));
for (int i = 1; i < n; i++) {
  if(s.charAt(i)!=s.charAt(i-1)){
    str.append(s.charAt(i));
  }


}

  return str.toString() ;
}
  

public static void main(String[] args) {
        removeConsecutive sol = new removeConsecutive();
        String s = "aabbccdde";
        System.out.println(sol.removeConsecutiveCharacter(s));
}
}
