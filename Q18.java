public class Q18 {
  public static void main(String[] args) {
    int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 10 };
        int k=2;
int n =arr.length;
  k = k % n; // handle if k > n

int rotated[]=new int [n];
int index=0;
for (int i = k; i < n; i++) {
  rotated[index++]=arr[i];
}

for (int i = 0; i < k; i++) {
  rotated[index++]=arr[i];
}

for (int element : rotated) {
  System.out.print(element+" ");
}

  }

}
