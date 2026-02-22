public class Q4 {
  // public static void main(String[] args) {

  //   // int N = 100;
  //   // int count =0;
  //   // for (int i = 1; i <= N; i++) {
  //   //   if (isprime(i)) {
  //   //     System.out.println(i);
  //   //     count++;
  //   //   }
  //   // }
  //   // System.out.println(count);

  //   int num = 11;
  //   // boolean value = isprime(num);

  //   if (isprime(num)) {
  //   System.out.println("it is prime number");
  //   } else {
  //   System.out.println("it is not prime number");
  //   }
  // }

  // static boolean isprime(int n) {
  //   if (n <= 1)
  //     return false;

  //   for (int i = 2; i < Math.sqrt(n); i++) {
  //     if (n % i == 0) {
  //       return false;
  //     }

  //   }

  //   return true;

  // }

public static void main(String[] args) {
    int first=5;
    int end =15;

    for(int i=first;i<=end;i++){
      if(rangeprime(i)){
        System.out.println(i);
      }
    }
}





public static boolean  rangeprime(int n ){
if(n==1){
  return false;
}

for(int i =2;i<=Math.sqrt(n);i++){
if(n%i==0){
  return false;
}
}

return true;
}

}






