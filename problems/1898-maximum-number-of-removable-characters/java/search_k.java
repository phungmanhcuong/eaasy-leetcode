class Solution {
    public int maximumRemovals(String s, String p, int[] removable) {
        int lo = 0;
        int hi = removable.length; // the largest k that keeps p a subsequence
        while (lo < hi) {
            int mid = (lo + hi + 1) / 2;
            if (stillSubsequence(s, p, removable, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    private boolean stillSubsequence(String s, String p, int[] removable, int k) {
        boolean[] gone = new boolean[s.length()];
        for (int i = 0; i < k; i++) {
            gone[removable[i]] = true;
        }
        int j = 0;
        for (int i = 0; i < s.length() && j < p.length(); i++) {
            if (!gone[i] && s.charAt(i) == p.charAt(j)) {
                j++; // matched the next letter of p
            }
        }
        return j == p.length();
    }
}
