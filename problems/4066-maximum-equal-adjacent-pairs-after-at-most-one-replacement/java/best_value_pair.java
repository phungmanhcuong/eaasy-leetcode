class Solution {
    public int maxEqualAdjacentPairs(int[] nums) {
        int equal = 0;
        Map<Long, Integer> pairCount = new HashMap<>(); // neighbours with two different values, as an unordered pair
        int best = 0;
        for (int i = 0; i + 1 < nums.length; i++) {
            int a = nums[i];
            int b = nums[i + 1];
            if (a == b) {
                equal++;
            } else {
                long key = (long) Math.min(a, b) * 2_000_000_007L + Math.max(a, b);
                best = Math.max(best, pairCount.merge(key, 1, Integer::sum));
            }
        }
        return equal + best; // replace one value of the best pair with the other
    }
}
