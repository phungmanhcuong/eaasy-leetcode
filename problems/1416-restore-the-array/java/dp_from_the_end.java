class Solution {
    public int numberOfArrays(String s, int k) {
        final int mod = 1_000_000_007;
        int n = s.length();
        int[] ways = new int[n + 1]; // ways[i]: ways to split s[i..]
        ways[n] = 1;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == '0') {
                continue; // no number may start with 0
            }
            long value = 0;
            for (int j = i; j < n; j++) {
                value = value * 10 + (s.charAt(j) - '0');
                if (value > k) {
                    break; // longer numbers are only bigger
                }
                ways[i] = (ways[i] + ways[j + 1]) % mod; // first number s[i..j], then split the rest
            }
        }
        return ways[0];
    }
}
