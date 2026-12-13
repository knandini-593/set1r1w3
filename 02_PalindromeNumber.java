import java.util.*;
public class PalindromeNumber {
 public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  long n = sc.nextLong(), x = n, rev = 0;
  if (n < 0) { System.out.println("Not Palindrome"); return; }
  while (x > 0) { rev = rev * 10 + x % 10; x /= 10; }
  System.out.println(n == rev ? "Palindrome" : "Not Palindrome");
 }
}
