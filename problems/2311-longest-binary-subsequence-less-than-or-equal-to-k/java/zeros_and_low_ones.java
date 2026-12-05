class Solution {
    public int longestSubsequence(String s, int k) {
        int n = s.length();
        int length = 0;
        long value = 0;
        for (int i = n - 1; i >= 0; i--) { // from the right: the place value of each kept bit
            int place = n - 1 - i;
            if (s.charAt(i) == '0') {
                length++; // a 0 never adds value
            } else if (place < 31 && value + (1L << place) <= k) {
                value += 1L << place; // a 1 here still fits
                length++;
            }
        }
        return length;
    }
}
