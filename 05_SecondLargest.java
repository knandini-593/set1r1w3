import java.util.*;
public class SecondLargest {
 public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  int n = sc.nextInt();
  long max = Long.MIN_VALUE, second = Long.MIN_VALUE;
  for (int i = 0; i < n; i++) {
   long x = sc.nextLong();
   if (x > max) { second = max; max = x; }
   else if (x < max && x > second) second = x;
  }
  System.out.println(second == Long.MIN_VALUE ? "No Second Largest" : second);
 }
}
