class Solution {
    public int minOperations(List<Integer> nums, int k) {
        boolean[] have = new boolean[k + 1];
        int missing = k; // values 1..k not collected yet
        for (int i = nums.size() - 1; ; i--) {
            int x = nums.get(i);
            if (x <= k && !have[x]) {
                have[x] = true;
                missing--;
            }
            if (missing == 0) {
                return nums.size() - i; // numbers taken from the end
            }
        }
    }
}
