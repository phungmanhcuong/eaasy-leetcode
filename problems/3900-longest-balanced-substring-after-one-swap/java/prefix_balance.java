class Solution {
    public int longestBalanced(String s) {
        int n = s.length();
        int[] pre = new int[n + 1]; // +1 for '1', -1 for '0'
        int zeros = 0;
        int ones = 0;
        for (int i = 0; i < n; i++) {
            boolean one = s.charAt(i) == '1';
            pre[i + 1] = pre[i] + (one ? 1 : -1);
            if (one) {
                ones++;
            } else {
                zeros++;
            }
        }
        List<List<Integer>> at = new ArrayList<>(); // positions of each prefix value (shifted by n)
        for (int v = 0; v <= 2 * n; v++) {
            at.add(new ArrayList<>());
        }
        for (int i = 0; i <= n; i++) {
            at.get(pre[i] + n).add(i);
        }
        int best = 0;
        for (int r = 1; r <= n; r++) {
            best = Math.max(best, r - earliest(at, pre[r], r, r)); // already balanced
            best = Math.max(best, r - earliest(at, pre[r] - 2, r, 2 * zeros)); // two more 1s: swap in an outside 0
            best = Math.max(best, r - earliest(at, pre[r] + 2, r, 2 * ones)); // two more 0s: swap in an outside 1
        }
        return best;
    }

    /** Earliest start l (r - maxLen <= l < r) with prefix value v, or r if none. */
    private int earliest(List<List<Integer>> at, int v, int r, int maxLen) {
        int key = v + at.size() / 2;
        if (key < 0 || key >= at.size()) {
            return r;
        }
        List<Integer> list = at.get(key);
        int lo = 0;
        int hi = list.size();
        int from = r - maxLen;
        while (lo < hi) { // first position >= from
            int mid = (lo + hi) / 2;
            if (list.get(mid) < from) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        if (lo < list.size() && list.get(lo) < r) {
            return list.get(lo);
        }
        return r;
    }
}
