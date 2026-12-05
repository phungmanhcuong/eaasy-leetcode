class Solution {
    public int countCompleteSubstrings(String word, int k) {
        int total = 0;
        int start = 0;
        for (int i = 1; i <= word.length(); i++) {
            if (i == word.length() || Math.abs(word.charAt(i) - word.charAt(i - 1)) > 2) {
                total += countPiece(word.substring(start, i), k); // no good substring crosses a big jump
                start = i;
            }
        }
        return total;
    }

    private int countPiece(String s, int k) {
        int count = 0;
        for (int d = 1; d <= 26 && d * k <= s.length(); d++) { // d different letters, each k times
            int len = d * k;
            int[] freq = new int[26];
            int exact = 0; // letters that appear exactly k times in the window
            for (int i = 0; i < s.length(); i++) {
                int c = s.charAt(i) - 'a';
                freq[c]++;
                if (freq[c] == k) {
                    exact++;
                } else if (freq[c] == k + 1) {
                    exact--;
                }
                if (i >= len) { // the leftmost letter falls out
                    int old = s.charAt(i - len) - 'a';
                    freq[old]--;
                    if (freq[old] == k) {
                        exact++;
                    } else if (freq[old] == k - 1) {
                        exact--;
                    }
                }
                if (i >= len - 1 && exact == d) {
                    count++; // d letters with exactly k each fill the whole window
                }
            }
        }
        return count;
    }
}
