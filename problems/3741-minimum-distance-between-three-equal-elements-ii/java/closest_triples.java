class Solution {
    public int minimumDistance(int[] nums) {
        Map<Integer, List<Integer>> where = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            where.computeIfAbsent(nums[i], z -> new ArrayList<>()).add(i);
        }
        int best = Integer.MAX_VALUE;
        for (List<Integer> pos : where.values()) {
            for (int t = 0; t + 2 < pos.size(); t++) {
                best = Math.min(best, 2 * (pos.get(t + 2) - pos.get(t))); // |i-j| + |j-k| + |k-i|
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
