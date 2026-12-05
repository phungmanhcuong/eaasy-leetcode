class Solution {
    public int minOperations(int[] nums, int k) {
        int count = 0;
        for (int x : nums) {
            if (x < k) {
                count++; // must be removed
            }
        }
        return count;
    }
}
