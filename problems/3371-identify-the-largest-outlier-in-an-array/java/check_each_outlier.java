class Solution {
    public int getLargestOutlier(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        long total = 0;
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
            total += x;
        }
        int best = Integer.MIN_VALUE;
        for (int x : nums) { // try x as the outlier
            long rest = total - x;
            if (rest % 2 != 0) {
                continue;
            }
            long s = rest / 2; // the "sum" number would have to be this
            if (s < Integer.MIN_VALUE || s > Integer.MAX_VALUE) {
                continue;
            }
            int need = s == x ? 2 : 1; // it must be a different index from x
            if (count.getOrDefault((int) s, 0) >= need) {
                best = Math.max(best, x);
            }
        }
        return best;
    }
}
