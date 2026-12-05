class Solution {
    public int[] transformArray(int[] nums) {
        int evens = 0;
        for (int x : nums) {
            if (x % 2 == 0) {
                evens++;
            }
        }
        int[] res = new int[nums.length];
        for (int i = evens; i < res.length; i++) {
            res[i] = 1; // after sorting, all 0s come first
        }
        return res;
    }
}
