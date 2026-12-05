class Solution {
    public int findTheLongestSubstring(String s) {
        int[] first = new int[32]; // first[mask]: the earliest prefix length with this parity pattern
        Arrays.fill(first, -2);
        first[0] = -1; // the empty prefix: every vowel seen 0 times (even)
        int mask = 0;
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            int bit = "aeiou".indexOf(s.charAt(i));
            if (bit >= 0) {
                mask ^= 1 << bit; // flip the parity of this vowel
            }
            if (first[mask] == -2) {
                first[mask] = i;
            } else {
                best = Math.max(best, i - first[mask]); // between equal masks every vowel count is even
            }
        }
        return best;
    }
}
