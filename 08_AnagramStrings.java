import java.util.*;
public class AnagramStrings {
 public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  String a = sc.nextLine().replaceAll("\\s+", "").toLowerCase();
  String b = sc.nextLine().replaceAll("\\s+", "").toLowerCase();
  if (a.length() != b.length()) { System.out.println("Not Anagram"); return; }
  int[] count = new int[65536];
  for (int i = 0; i < a.length(); i++) { count[a.charAt(i)]++; count[b.charAt(i)]--; }
  for (int x : count) if (x != 0) { System.out.println("Not Anagram"); return; }
  System.out.println("Anagram");
 }
}
