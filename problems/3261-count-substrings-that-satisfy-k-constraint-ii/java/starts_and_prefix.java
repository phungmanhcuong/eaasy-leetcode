class Solution {
    public long[] countKConstraintSubstrings(String s, int k, int[][] queries) {
        int n = s.length();
        int[] first = new int[n]; // leftmost start that works for end i (never moves left)
        long[] pre = new long[n + 1]; // pre[i + 1]: sum over ends 0..i of (i - first[i] + 1)
        int[] count = new int[2];
        int left = 0;
        for (int i = 0; i < n; i++) {
            count[s.charAt(i) - '0']++;
            while (count[0] > k && count[1] > k) {
                count[s.charAt(left) - '0']--;
                left++;
            }
            first[i] = left;
            pre[i + 1] = pre[i] + (i - left + 1);
        }
        long[] res = new long[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int l = queries[q][0];
            int r = queries[q][1];
            int lo = l;
            int hi = r + 1; // the first end in [l, r] whose leftmost start is at least l
            while (lo < hi) {
                int mid = (lo + hi) / 2;
                if (first[mid] >= l) {
                    hi = mid;
                } else {
                    lo = mid + 1;
                }
            }
            long len = lo - l; // ends l..lo-1: every start from l works
            res[q] = len * (len + 1) / 2 + (pre[r + 1] - pre[lo]);
        }
        return res;
    }
}
