class Solution {
    public long countSubstrings(String s, char c) {
        long m = 0;
        for (char ch : s.toCharArray()) {
            if (ch == c) {
                m++;
            }
        }
        return m * (m + 1) / 2; // choose the first and the last copy (possibly the same one)
    }
}
