class Solution {
    public long validSubstringCount(String word1, String word2) {
        int[] need = new int[26];
        int missing = 0; // letter types where we still have too few
        for (char c : word2.toCharArray()) {
            if (need[c - 'a']++ == 0) {
                missing++;
            }
        }
        int n = word1.length();
        long total = 0;
        for (int i = 0; i < n; i++) {
            int[] have = new int[26];
            int left = missing;
            for (int j = i; j < n; j++) {
                int c = word1.charAt(j) - 'a';
                if (++have[c] == need[c]) {
                    left--;
                }
                if (left == 0) {
                    total += n - j; // this end and every later end work
                    break;
                }
            }
        }
        return total;
    }
}
