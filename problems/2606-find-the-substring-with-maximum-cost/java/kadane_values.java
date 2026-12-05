class Solution {
    public int maximumCostSubstring(String s, String chars, int[] vals) {
        int[] value = new int[26];
        for (int c = 0; c < 26; c++) {
            value[c] = c + 1; // by default, the letter's place in the alphabet
        }
        for (int i = 0; i < chars.length(); i++) {
            value[chars.charAt(i) - 'a'] = vals[i];
        }
        int best = 0; // the empty substring
        int cur = 0;
        for (char c : s.toCharArray()) {
            cur = Math.max(0, cur) + value[c - 'a']; // extend, or start fresh
            best = Math.max(best, cur);
        }
        return best;
    }
}
