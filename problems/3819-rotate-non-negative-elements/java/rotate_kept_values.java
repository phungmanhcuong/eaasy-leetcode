class Solution {
    public int[] rotateElements(int[] nums, int k) {
        List<Integer> pos = new ArrayList<>(); // where the non-negative numbers sit
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] >= 0) {
                pos.add(i);
            }
        }
        int m = pos.size();
        int[] res = nums.clone();
        for (int t = 0; t < m; t++) {
            res[pos.get(t)] = nums[pos.get((t + k) % m)]; // rotated left by k
        }
        return res;
    }
}
