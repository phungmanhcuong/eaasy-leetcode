class Solution {
    public int minAbsoluteDifference(List<Integer> nums, int x) {
        TreeSet<Integer> far = new TreeSet<>(); // values at least x indexes to the left
        int best = Integer.MAX_VALUE;
        for (int j = x; j < nums.size(); j++) {
            far.add(nums.get(j - x)); // this index just became far enough from j
            int v = nums.get(j);
            Integer below = far.floor(v);
            Integer above = far.ceiling(v);
            if (below != null) {
                best = Math.min(best, v - below);
            }
            if (above != null) {
                best = Math.min(best, above - v);
            }
        }
        return best;
    }
}
