import java.util.*;
public class RemoveDuplicates {
 public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  int n = sc.nextInt(), a[] = new int[n], size = 0;
  for (int i = 0; i < n; i++) a[i] = sc.nextInt();
  for (int i = 0; i < n; i++) {
   boolean found = false;
   for (int j = 0; j < size; j++) if (a[j] == a[i]) { found = true; break; }
   if (!found) a[size++] = a[i];
  }
  System.out.print("[");
  for (int i = 0; i < size; i++) System.out.print(a[i] + (i + 1 < size ? ", " : ""));
  System.out.println("]");
 }
}
