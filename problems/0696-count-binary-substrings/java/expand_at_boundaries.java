class Solution {
    public int countBinarySubstrings(String s) {
        int n = s.length();
        int count = 0;
        for (int i = 0; i + 1 < n; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) {
                continue; // not a boundary between two runs
            }
            int lo = i;
            int hi = i + 1;
            // grow while the left side keeps s[i] and the right side keeps s[i + 1]
            while (lo >= 0 && hi < n && s.charAt(lo) == s.charAt(i) && s.charAt(hi) == s.charAt(i + 1)) {
                count++;
                lo--;
                hi++;
            }
        }
        return count;
    }
}
