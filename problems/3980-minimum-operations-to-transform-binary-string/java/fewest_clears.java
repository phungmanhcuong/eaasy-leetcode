class Solution {
    public int minOperations(String s1, String s2) {
        int n = s1.length();
        int onesDiff = 0; // (1s in s2) - (1s in s1)
        for (int i = 0; i < n; i++) {
            onesDiff += (s2.charAt(i) - '0') - (s1.charAt(i) - '0');
        }
        int clears = 0;
        int coveredUpTo = -1; // spots up to here are touched by a chosen clear
        for (int p = 0; p < n; p++) {
            boolean mustClear = s1.charAt(p) == '1' && s2.charAt(p) == '0';
            if (!mustClear || p <= coveredUpTo) {
                continue;
            }
            if (n == 1) {
                return -1; // no neighbour to clear with
            }
            clears++;
            coveredUpTo = p + 1 < n ? p + 1 : p; // clear (p, p + 1), or (p - 1, p) at the end
        }
        return onesDiff + 3 * clears;
    }
}
