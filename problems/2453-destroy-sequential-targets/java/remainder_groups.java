class Solution {
    public int destroyTargets(int[] nums, int space) {
        Map<Integer, Integer> count = new HashMap<>(); // remainder -> how many targets
        for (int x : nums) {
            count.merge(x % space, 1, Integer::sum);
        }
        int best = Integer.MAX_VALUE;
        int most = 0;
        for (int x : nums) {
            int c = count.get(x % space);
            if (c > most || (c == most && x < best)) { // the smallest seed of a biggest group
                most = c;
                best = x;
            }
        }
        return best;
    }
}
