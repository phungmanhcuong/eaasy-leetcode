class Solution {
    public long countVowels(String word) {
        long n = word.length();
        long total = 0;
        for (int i = 0; i < n; i++) {
            if ("aeiou".indexOf(word.charAt(i)) >= 0) {
                total += (i + 1) * (n - i); // choices of start (0..i) times choices of end (i..n-1)
            }
        }
        return total;
    }
}
