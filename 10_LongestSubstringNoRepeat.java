import java.util.*;
public class LongestSubstringNoRepeat {
 public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  String s = sc.nextLine();
  int[] last = new int[65536]; Arrays.fill(last, -1);
  int left = 0, best = 0;
  for (int right = 0; right < s.length(); right++) {
   char c = s.charAt(right);
   left = Math.max(left, last[c] + 1); last[c] = right;
   best = Math.max(best, right - left + 1);
  }
  System.out.println(best);
 }
}
