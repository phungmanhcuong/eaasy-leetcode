class Solution {
    public long minimumMoves(int[] nums, int k, int maxChanges) {
        int n = nums.length;
        int near = 0;
        for (int i = 0; i < n; i++) { // longest run of ones, up to 3: costs 0, 1, 1
            int run = 0;
            for (int j = i; j < n && j < i + 3 && nums[j] == 1; j++) {
                run++;
            }
            near = Math.max(near, run);
        }
        near = Math.min(near, k);
        if (maxChanges >= k - near) {
            return Math.max(near - 1, 0) + 2L * (k - near); // nearby ones, then made-up ones at 2 each
        }
        List<Integer> pos = new ArrayList<>(); // where the real ones are
        for (int i = 0; i < n; i++) {
            if (nums[i] == 1) {
                pos.add(i);
            }
        }
        int need = k - maxChanges; // real ones we must walk over
        long[] pre = new long[pos.size() + 1];
        for (int i = 0; i < pos.size(); i++) {
            pre[i + 1] = pre[i] + pos.get(i);
        }
        long best = Long.MAX_VALUE;
        for (int l = 0; l + need <= pos.size(); l++) { // a block of neighbouring ones, Alice at its median
            int r = l + need - 1;
            int mid = (l + r) / 2;
            long m = pos.get(mid);
            long cost = m * (mid - l) - (pre[mid] - pre[l]) + (pre[r + 1] - pre[mid + 1]) - m * (r - mid);
            best = Math.min(best, cost);
        }
        return best + 2L * maxChanges;
    }
}
