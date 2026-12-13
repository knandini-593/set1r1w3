import java.util.*;
public class CharacterFrequency {
 public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  String s = sc.nextLine();
  int[] count = new int[65536];
  for (char c : s.toCharArray()) count[c]++;
  boolean first = true;
  for (char c : s.toCharArray()) if (count[c] > 0) {
   if (!first) System.out.print(", ");
   System.out.print(c + "=" + count[c]); first = false; count[c] = 0;
  }
 }
}
