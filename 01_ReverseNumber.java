import java.util.*;
public class ReverseNumber {
 public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  long n = sc.nextLong(), x = Math.abs(n), rev = 0;
  while (x > 0) { rev = rev * 10 + x % 10; x /= 10; }
  System.out.println(n < 0 ? -rev : rev);
 }
}
