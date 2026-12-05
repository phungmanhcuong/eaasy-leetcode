class Solution {
    public int minLength(String s, int numOps) {
        int n = s.length();
        int lo = 1;
        int hi = n;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (flipsNeeded(s, mid) <= numOps) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** Fewest flips so that no run is longer than len. */
    private int flipsNeeded(String s, int len) {
        int n = s.length();
        if (len == 1) { // the string must alternate: 0101... or 1010...
            int diff = 0;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) - '0' != i % 2) {
                    diff++;
                }
            }
            return Math.min(diff, n - diff);
        }
        int flips = 0;
        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && s.charAt(j) == s.charAt(i)) {
                j++;
            }
            flips += (j - i) / (len + 1); // flip every (len + 1)-th character of the run
            i = j;
        }
        return flips;
    }
}
