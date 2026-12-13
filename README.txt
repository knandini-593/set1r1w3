SET 1 - OPTIMIZED JAVA PROGRAMS WITH DYNAMIC INPUT

Compile example:
 javac 01_ReverseNumber.java
 java ReverseNumber

INPUT FORMATS
1. Reverse: one integer.
2. Palindrome: one integer.
3. Prime range: start end.
4. Armstrong: one non-negative integer.
5. Second largest: N then N integers.
6. Remove duplicates: N then N integers.
7. Character frequency: one full line.
8. Anagram: first string line, second string line.
9. Subarray sum: N, N positive integers, target.
10. Longest substring: one full line.

TIME / EXTRA SPACE
1 O(D)/O(1); 2 O(D)/O(1); 3 trial division O(R*sqrt(R))/O(1);
4 O(D^2)/O(1); 5 O(N)/O(1); 6 O(N^2)/O(1);
7 O(N+65536)/O(1) fixed counter; 8 O(N+65536)/O(1) fixed counter;
9 O(N)/O(1); 10 O(N+65536)/O(1) fixed last-seen array.

NOTES
- All inputs are taken dynamically with Scanner.
- Remove Duplicates preserves first occurrence and uses no collections.
- Anagram ignores spaces and letter case.
- Subarray Given Sum uses sliding window and assumes positive integers.
- Prime numbers are checked only up to square root.
- Longest substring prints its length.
