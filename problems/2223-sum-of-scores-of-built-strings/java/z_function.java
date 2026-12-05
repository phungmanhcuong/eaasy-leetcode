class Solution {
    public long sumScores(String s) {
        int n = s.length();
        int[] z = new int[n]; // z[i]: longest common prefix of s and s[i:]
        long total = n; // the whole string matches itself fully
        for (int i = 1, l = 0, r = 0; i < n; i++) {
            if (i < r) {
                z[i] = Math.min(r - i, z[i - l]); // reuse what the window [l, r) already matched
            }
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) {
                z[i]++;
            }
            if (i + z[i] > r) {
                l = i;
                r = i + z[i];
            }
            total += z[i];
        }
        return total;
    }
}
