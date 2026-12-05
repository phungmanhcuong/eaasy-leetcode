class Solution {
    public int countMagicalPairs(String s) {
        int n = s.length();
        long total = 0;
        for (int j = 0; j + 1 < n; j++) { // s1 ends at j, s2 starts at j + 1
            long[] left = new long[27]; // left substrings by number of different letters
            boolean[] seen = new boolean[26];
            int distinct = 0;
            for (int i = j; i >= 0; i--) {
                if (!seen[s.charAt(i) - 'a']) {
                    seen[s.charAt(i) - 'a'] = true;
                    distinct++;
                }
                left[distinct]++;
            }
            seen = new boolean[26];
            distinct = 0;
            for (int k = j + 1; k < n; k++) {
                if (!seen[s.charAt(k) - 'a']) {
                    seen[s.charAt(k) - 'a'] = true;
                    distinct++;
                }
                total += left[distinct]; // pairs with the same number of different letters
            }
        }
        return (int) total;
    }
}
