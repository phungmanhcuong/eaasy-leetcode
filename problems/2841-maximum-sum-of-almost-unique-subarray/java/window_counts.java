class Solution {
    public long maxSum(List<Integer> nums, int m, int k) {
        Map<Integer, Integer> count = new HashMap<>(); // values inside the window
        long sum = 0;
        long best = 0;
        for (int i = 0; i < nums.size(); i++) {
            int x = nums.get(i);
            count.merge(x, 1, Integer::sum);
            sum += x;
            if (i >= k) { // the leftmost value falls out
                int old = nums.get(i - k);
                if (count.merge(old, -1, Integer::sum) == 0) {
                    count.remove(old);
                }
                sum -= old;
            }
            if (i >= k - 1 && count.size() >= m) {
                best = Math.max(best, sum);
            }
        }
        return best;
    }
}
