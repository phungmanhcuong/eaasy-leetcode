class Solution {
    public boolean isPossibleDivide(int[] nums, int k) {
        if (nums.length % k != 0) {
            return false;
        }
        TreeMap<Integer, Integer> count = new TreeMap<>();
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
        }
        for (int start : count.keySet()) {
            int groups = count.get(start); // the smallest value left: every copy starts a group
            if (groups == 0) {
                continue;
            }
            for (int v = start; v < start + k; v++) {
                int have = count.getOrDefault(v, 0);
                if (have < groups) {
                    return false; // the run cannot be completed
                }
                count.put(v, have - groups);
            }
        }
        return true;
    }
}
