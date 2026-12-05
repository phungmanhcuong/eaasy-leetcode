class Solution {
    public long validSubstringCount(String word1, String word2) {
        int[] need = new int[26];
        int missing = 0; // letter types where the window has too few
        for (char c : word2.toCharArray()) {
            if (need[c - 'a']++ == 0) {
                missing++;
            }
        }
        long total = 0;
        int left = 0;
        for (int right = 0; right < word1.length(); right++) {
            int c = word1.charAt(right) - 'a';
            if (--need[c] == 0) {
                missing--;
            }
            while (missing == 0) { // still good without word1[left]?
                int d = word1.charAt(left) - 'a';
                if (need[d]++ == 0) {
                    missing++;
                }
                left++;
            }
            total += left; // starts 0..left-1 all give good substrings ending here
        }
        return total;
    }
}
