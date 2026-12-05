class Solution {
    public int minMoves(int[] nums, int k) {
        List<Long> q = new ArrayList<>(); // position of each one minus how many ones come before it
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                q.add((long) i - q.size()); // ones side by side get equal values
            }
        }
        int m = q.size();
        long[] prefix = new long[m + 1];
        for (int i = 0; i < m; i++) {
            prefix[i + 1] = prefix[i] + q.get(i);
        }
        long best = Long.MAX_VALUE;
        for (int start = 0; start + k <= m; start++) {
            int mid = start + k / 2; // move everyone toward the median
            long median = q.get(mid);
            long left = median * (mid - start) - (prefix[mid] - prefix[start]);
            long right = (prefix[start + k] - prefix[mid + 1]) - median * (start + k - mid - 1);
            best = Math.min(best, left + right);
        }
        return (int) best;
    }
}
