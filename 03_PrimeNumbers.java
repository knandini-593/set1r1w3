import java.util.*;
public class PrimeNumbers {
 static boolean prime(int n) {
  if (n < 2) return false;
  for (int i = 2; i <= n / i; i++) if (n % i == 0) return false;
  return true;
 }
 public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  int a = sc.nextInt(), b = sc.nextInt();
  for (int n = Math.max(2, Math.min(a,b)); n <= Math.max(a,b); n++)
   if (prime(n)) System.out.print(n + " ");
 }
}
