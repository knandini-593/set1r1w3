import java.util.*;
public class ArmstrongNumber {
 public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  long n = sc.nextLong(), x = n, sum = 0;
  if (n < 0) { System.out.println("Not Armstrong"); return; }
  int digits = Long.toString(n).length();
  while (x > 0) {
   int d = (int)(x % 10); long p = 1;
   for (int i = 0; i < digits; i++) p *= d;
   sum += p; x /= 10;
  }
  System.out.println(sum == n ? "Armstrong" : "Not Armstrong");
 }
}
