import java.util.*;
public class SubarrayGivenSum {
 public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  int n = sc.nextInt(); long[] a = new long[n];
  for (int i = 0; i < n; i++) a[i] = sc.nextLong();
  long target = sc.nextLong(), sum = 0; int left = 0;
  for (int right = 0; right < n; right++) {
   sum += a[right];
   while (sum > target && left <= right) sum -= a[left++];
   if (sum == target) {
    System.out.print("[");
    for (int i = left; i <= right; i++) System.out.print(a[i] + (i < right ? ", " : ""));
    System.out.println("]"); return;
   }
  }
  System.out.println("No Subarray Found");
 }
}
